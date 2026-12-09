package com.projeto.biblioteca.services;

import com.projeto.biblioteca.entities.Bibliotecario;
import com.projeto.biblioteca.exceptions.BibliotecarioInvalidoException;
import com.projeto.biblioteca.repositories.BibliotecarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BibliotecarioService {
    private final BibliotecarioRepository bibliotecarioRepository;

    public BibliotecarioService(BibliotecarioRepository bibliotecarioRepository) {
        this.bibliotecarioRepository = bibliotecarioRepository;
    }

    public Bibliotecario cadastrarBibliotecario(Bibliotecario bibliotecario) {
        return bibliotecarioRepository.save(bibliotecario);
    }

    public Bibliotecario buscarBibliotecario (Long id) throws BibliotecarioInvalidoException {
        if(!bibliotecarioRepository.existsById(id)) {
            throw new BibliotecarioInvalidoException("Bibliotecário não encontrado!");
        }
        return bibliotecarioRepository.findById(id).get();
    }

    public Bibliotecario atualizarBibliotecario (Long id, Bibliotecario bibliotecario) throws BibliotecarioInvalidoException {
        if(!bibliotecarioRepository.existsById(id)){
            throw new BibliotecarioInvalidoException("Bibliotecário não encontrado!");
        }
        Bibliotecario bibliotecarioAtualizado= bibliotecarioRepository.findById(id).get();
        bibliotecarioAtualizado.setNome(bibliotecario.getNome());
        bibliotecarioAtualizado.setEmail(bibliotecario.getEmail());
        bibliotecarioAtualizado.setMatricula(bibliotecario.getMatricula());

        return bibliotecarioRepository.save(bibliotecarioAtualizado);
    }

    public String removerBibliotecario(Long id) throws BibliotecarioInvalidoException {
        if(!bibliotecarioRepository.existsById(id)) {
            throw new BibliotecarioInvalidoException("Bibliotecário não encontrado!");
        }
        bibliotecarioRepository.deleteById(id);
        return "Bibliotecário deletado!";

    }

    public List<Bibliotecario> listarBibliotecarios() {
        return bibliotecarioRepository.findAll();
    }

}