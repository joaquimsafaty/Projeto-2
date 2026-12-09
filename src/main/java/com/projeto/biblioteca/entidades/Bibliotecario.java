package com.projeto.biblioteca.entidades;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "bibliotecario")
@NoArgsConstructor
@Getter
@Setter
public class Bibliotecario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String matricula;
    @OneToMany(mappedBy = "bibliotecario")
    @JsonManagedReference("bibliotecario-emprestimos")
    private List<Emprestimo> emprestimos= new ArrayList<Emprestimo>();

}
