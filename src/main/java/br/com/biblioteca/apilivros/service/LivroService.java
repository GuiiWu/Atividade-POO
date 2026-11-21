package br.com.biblioteca.apilivros.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.biblioteca.apilivros.exception.LivroNaoEncontradoException;
import br.com.biblioteca.apilivros.model.Livro;
import br.com.biblioteca.apilivros.repository.LivroRepository;

@Service
public class LivroService {

    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public Livro salvar(Livro livro) {
        livro.setId(null);
        return livroRepository.save(livro);
    }

    public List<Livro> listarTodos() {
        return livroRepository.findAll();
    }

    public Livro buscarPorId(Long id) {
        return livroRepository.findById(id)
                .orElseThrow(() -> new LivroNaoEncontradoException(id));
    }

    public Livro atualizar(Long id, Livro dados) {
        Livro livro = buscarPorId(id);
        livro.setTitulo(dados.getTitulo());
        livro.setAutor(dados.getAutor());
        livro.setCodigoIsbn(dados.getCodigoIsbn());
        livro.setPreco(dados.getPreco());
        livro.setAnoPublicacao(dados.getAnoPublicacao());
        return livroRepository.save(livro);
    }

    public void excluir(Long id) {
        Livro livro = buscarPorId(id);
        livroRepository.delete(livro);
    }
}
