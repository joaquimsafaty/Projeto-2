package com.kaic.biblioteca.controllers;


import com.projeto.biblioteca.entities.Multa;
import com.projeto.biblioteca.services.MultaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/multas")
public class MultaController {

    private final MultaService multaService;

    public MultaController(MultaService multaService) {
        this.multaService = multaService;
    }

    @GetMapping
    public List<Multa> listaMultas() {
        return multaService.listarMultas();
    }

    @GetMapping("/{id}")
    public Multa buscaMulta(@PathVariable Long id) {
        return multaService.buscarMultaPorId(id);
    }

   @DeleteMapping("/{id}")
    public String deleteMulta(@PathVariable Long id) {
        return multaService.removerMulta(id);

   }
   @PostMapping("/{emprestimoID}")
    public Multa criarMulta(@PathVariable Long emprestimoID){
        return multaService.aplicarMulta(emprestimoID);
   }
}
