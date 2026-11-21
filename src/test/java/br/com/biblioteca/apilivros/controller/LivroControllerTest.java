package br.com.biblioteca.apilivros.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import br.com.biblioteca.apilivros.exception.LivroNaoEncontradoException;
import br.com.biblioteca.apilivros.model.Livro;
import br.com.biblioteca.apilivros.service.LivroService;

@WebMvcTest(LivroController.class)
class LivroControllerTest {

    private static final String JSON_LIVRO = """
            {"titulo": "Dom Casmurro", "autor": "Machado de Assis",
             "codigoIsbn": "123456", "preco": 54.99, "anoPublicacao": "2025-01-01"}
            """;

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private LivroService livroService;

    private Livro criarLivro(Long id) {
        Livro livro = new Livro("Dom Casmurro", "Machado de Assis", "123456",
                new BigDecimal("54.99"), LocalDate.of(2025, 1, 1));
        livro.setId(id);
        return livro;
    }

    @Test
    void deveSalvarLivro() throws Exception {
        when(livroService.salvar(any(Livro.class))).thenReturn(criarLivro(1L));

        mockMvc.perform(post("/livros").contentType(MediaType.APPLICATION_JSON).content(JSON_LIVRO))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/livros/1"))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.anoPublicacao").value("2025-01-01"));
    }

    @Test
    void naoDeveSalvarLivroSemTitulo() throws Exception {
        String json = """
                {"autor": "Machado de Assis", "codigoIsbn": "123456",
                 "preco": 54.99, "anoPublicacao": "2025-01-01"}
                """;

        mockMvc.perform(post("/livros").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.titulo").exists());
    }

    @Test
    void deveListarLivros() throws Exception {
        when(livroService.listarTodos()).thenReturn(List.of(criarLivro(1L), criarLivro(2L)));

        mockMvc.perform(get("/livros"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void deveBuscarLivroPorId() throws Exception {
        when(livroService.buscarPorId(1L)).thenReturn(criarLivro(1L));

        mockMvc.perform(get("/livros/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Dom Casmurro"));
    }

    @Test
    void deveRetornar404QuandoLivroNaoExiste() throws Exception {
        when(livroService.buscarPorId(99L)).thenThrow(new LivroNaoEncontradoException(99L));

        mockMvc.perform(get("/livros/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void deveAtualizarLivro() throws Exception {
        when(livroService.atualizar(eq(1L), any(Livro.class))).thenReturn(criarLivro(1L));

        mockMvc.perform(put("/livros/1").contentType(MediaType.APPLICATION_JSON).content(JSON_LIVRO))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void deveExcluirLivro() throws Exception {
        mockMvc.perform(delete("/livros/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void deveRetornar404AoExcluirLivroQueNaoExiste() throws Exception {
        doThrow(new LivroNaoEncontradoException(99L)).when(livroService).excluir(99L);

        mockMvc.perform(delete("/livros/99"))
                .andExpect(status().isNotFound());
    }
}
