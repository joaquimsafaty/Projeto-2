package com.projeto.biblioteca.repositories;

import com.projeto.biblioteca.entities.Multa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface MultaRepository extends JpaRepository<Multa, Long> {
    boolean existsByEmprestimo_Usuario_IdAndDataExpiracaoAfter(Long usuarioID, LocalDate data);
    boolean existsByEmprestimo_Id(Long emprestimoID);
}

