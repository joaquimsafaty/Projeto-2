package com.projeto.biblioteca.controllers;

import com.projeto.biblioteca.entities.Emprestimo;
import com.projeto.biblioteca.services.EmprestimoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/emprestimo")
public class EmprestimoController {
    private final EmprestimoService emprestimoService;

    public EmprestimoController(EmprestimoService emprestimoService) {
        this.emprestimoService = emprestimoService;
    }

    @PostMapping("/solicitar/{usuarioID}/{livroID}")
    public Emprestimo solicitarEmprestimo(@PathVariable Long usuarioID, @PathVariable Long livroID){
        return emprestimoService.solicitarEmprestimo(usuarioID, livroID);
    }

    @GetMapping
    public List<Emprestimo> listaEmprestimos(){
        return emprestimoService.listaEmprestimos();
    }

    @PatchMapping("/aprovar/{emprestimoID}/{bibliotecarioID}")
    public Emprestimo aprovarEmprestimo(@PathVariable Long emprestimoID, @PathVariable Long bibliotecarioID){
        return emprestimoService.aprovarEmprestimo(emprestimoID, bibliotecarioID);
    }

    @PatchMapping("/recusar/{emprestimoID}/{bibliotecarioID}")
    public Emprestimo recusarEmprestimo(@PathVariable Long emprestimoID, @PathVariable Long bibliotecarioID){
        return emprestimoService.recusarEmprestimo(emprestimoID, bibliotecarioID);
    }

    @PatchMapping("/devolver/{emprestimoID}")
    public Emprestimo devolverEmprestimo(@PathVariable Long emprestimoID){
        return emprestimoService.devolverEmprestimo(emprestimoID);
    }



}
