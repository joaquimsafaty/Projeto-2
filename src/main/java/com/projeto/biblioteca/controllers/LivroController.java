package com.projeto.biblioteca.controllers;

import com.projeto.biblioteca.entities.Livros;
import com.projeto.biblioteca.services.LivroService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
public class LivroController {
    private final LivroService livroService;

    public LivroController(LivroService livroService) {
        this.livroService = livroService;
    }

    @GetMapping
    public List<Livros> listarLivros(){
        return livroService.listarLivros();
    }

    @PostMapping
    public Livros adicionarLivro(@RequestBody Livros livro){
        return livroService.cadastrarLivro(livro);
    }

    @PutMapping("/{id}")
    public Livros atualizarLivro(@PathVariable Long id, @RequestBody Livros livro){
        return livroService.atualizarLivro(id,livro);
    }

    @GetMapping("/disponiveis")
    public List<Livros> listarLivrosDisponivel(){
        return livroService.listarLivrosDisponives();
    }

    @DeleteMapping("/{id}")
    public String removerLivro(@PathVariable Long id){
        return livroService.removerLivro(id);
    }

    @GetMapping("/{id}")
    public Livros buscarLivroPorId(@PathVariable Long id){
        return livroService.buscarLivros(id);
    }

}