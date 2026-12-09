package com.projeto.biblioteca.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.projeto.biblioteca.enums.StatusEmprestimo;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name= "emprestimos")
@NoArgsConstructor
@Getter
@Setter
public class Emprestimo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate dataSolicitacao;
    private LocalDate dataAprovacao;
    private LocalDate dataPrevistaDevolucao;
    private LocalDate dataDevolucao;
    @Enumerated(EnumType.STRING)
    private StatusEmprestimo status;
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    @JsonBackReference("usuario-emprestimos")
    private Usuario usuario;
    @ManyToOne
    @JoinColumn(name= "livro_id")
    @JsonBackReference("livro-emprestimos")
    private Livros livro;
    @OneToOne(mappedBy = "emprestimo")
    private Multa multa;
    @ManyToOne()
    @JoinColumn(name= "bibliotecario_id")
    @JsonBackReference("bibliotecario-emprestimos")
    private Bibliotecario bibliotecario;


}
