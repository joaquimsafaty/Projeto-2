package com.projeto.biblioteca.controllers;

import com.projeto.biblioteca.entidades.Autor;
import com.projeto.biblioteca.services.AutorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/autor")
public class AutorController {
    private final AutorService autorService;

    public AutorController(AutorService autorService){
        this.autorService = autorService;
    }

    @GetMapping
    public List<Autor> listarAutores(){
        return autorService.buscarAutores();
    }

    @PostMapping
    public Autor salvarAutor(@RequestBody Autor autor){
        return autorService.cadastrarAutor(autor);
    }

    @PutMapping("/{id}")
    public Autor atualizarAutor(@PathVariable Long id, @RequestBody Autor autor){
        return autorService.editarAutor(id, autor);
    }

    @GetMapping("/{nome}")
    public Autor buscarAutor(@PathVariable String nome){
        return autorService.buscarAutorPorNome(nome);
    }

    @DeleteMapping("/{id}")
    public String deletarAutor(@PathVariable Long id){
        return autorService.deletarAutor(id);
    }
}