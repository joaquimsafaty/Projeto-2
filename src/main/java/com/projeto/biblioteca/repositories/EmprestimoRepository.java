package com.projeto.biblioteca.repositories;

import com.projeto.biblioteca.entities.Emprestimo;
import com.projeto.biblioteca.enums.StatusEmprestimo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {
    Long countByUsuarioIdAndStatusIn(Long usuarioID, Collection<StatusEmprestimo> status);
}
