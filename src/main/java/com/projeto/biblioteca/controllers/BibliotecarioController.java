package com.projeto.biblioteca.controllers;


import com.projeto.biblioteca.entities.Bibliotecario;
import com.projeto.biblioteca.services.BibliotecarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bibliotecario")
public class BibliotecarioController {
    private final BibliotecarioService bibliotecarioService;

    public BibliotecarioController(BibliotecarioService bibliotecarioService) {
        this.bibliotecarioService = bibliotecarioService;
    }

    @GetMapping
    public List<Bibliotecario> listarBibliotecarios() {
       return bibliotecarioService.listarBibliotecarios();
    }

    @GetMapping("/{id}")
    public Bibliotecario buscarBibliotecario(@PathVariable Long id) {
        return bibliotecarioService.buscarBibliotecario(id);
    }
    @PostMapping
    public Bibliotecario criarBibliotecario(@RequestBody Bibliotecario bibliotecario) {
        return bibliotecarioService.cadastrarBibliotecario(bibliotecario);
    }

    @PutMapping("/{id}")
    public Bibliotecario atualizarBibliotecario(@PathVariable Long id , @RequestBody Bibliotecario bibliotecario){
        return bibliotecarioService.atualizarBibliotecario(id,bibliotecario);
    }

    @DeleteMapping("/{id}")
    public String deletarBibliotecario(@PathVariable Long id){
        return bibliotecarioService.removerBibliotecario(id);
    }

}
