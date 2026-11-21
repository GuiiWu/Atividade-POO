package br.com.biblioteca.apilivros.exception;

public class LivroNaoEncontradoException extends RuntimeException {

    public LivroNaoEncontradoException(Long id) {
        super("Livro com id " + id + " não encontrado");
    }
}
