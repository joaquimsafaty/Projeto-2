package com.projeto.biblioteca.entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.projeto.biblioteca.enums.StatusLivro;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name= "livros")
@Getter
@Setter
@NoArgsConstructor
public class Livros {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String isbn;
    private Integer anoPublicacao;
    private int quantidade;
    private int quantidadeDisponivel;
    @Enumerated(EnumType.STRING)
    private StatusLivro status;
    @OneToMany(mappedBy = "livro")
    @JsonManagedReference("livro-emprestimos")
    private List<Emprestimo> emprestimos= new ArrayList<Emprestimo>();
    @ManyToMany
    @JoinTable(name = "livros_autores",
            joinColumns = @JoinColumn(name= "livro_id"),
            inverseJoinColumns = @JoinColumn(name= "autor_id"))
    private List<Autor> autores= new ArrayList<>();

}