package com.projeto.biblioteca.repositories;

import com.kaic.biblioteca.entities.Bibliotecario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BibliotecarioRepository extends JpaRepository<Bibliotecario, Long> {

}
