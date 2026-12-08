package com.projeto.biblioteca.repositories;

import com.projeto.biblioteca.entidades.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AutorRepository extends JpaRepository<Autor, Long> {
    Autor findByNome(String nome);
}