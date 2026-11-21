package br.com.biblioteca.apilivros.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.biblioteca.apilivros.model.Livro;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Long> {
}
