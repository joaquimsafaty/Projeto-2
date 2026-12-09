package com.projeto.biblioteca.repositories;

import com.projeto.biblioteca.entities.Livros;
import com.projeto.biblioteca.enums.StatusLivro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LivroRepository extends JpaRepository<Livros,Long> {
    List<Livros> findByStatus(StatusLivro status);
}

