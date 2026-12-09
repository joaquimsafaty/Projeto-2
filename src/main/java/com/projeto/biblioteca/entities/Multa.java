package com.projeto.biblioteca.entities;

import com.projeto.biblioteca.enums.StatusMulta;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name= "multas")
@Getter
@Setter
@NoArgsConstructor
public class Multa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate dataAplicacao;
    private LocalDate dataExpiracao;
    @Enumerated(EnumType.STRING)
    private StatusMulta status;
    @OneToOne
    @JoinColumn(name = "emprestimo_id")
    private Emprestimo emprestimo;
}