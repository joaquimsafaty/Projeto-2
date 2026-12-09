package com.projeto.biblioteca.repositories;

import com.projeto.biblioteca.entities.Bibliotecario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BibliotecarioRepository extends JpaRepository<Bibliotecario, Long> {

}
