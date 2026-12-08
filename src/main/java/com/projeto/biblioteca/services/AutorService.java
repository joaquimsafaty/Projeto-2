package com.projeto.biblioteca.services;

import com.projeto.biblioteca.entidades.Autor;
import com.projeto.biblioteca.exceptions.AutorInvalidoException;
import com.projeto.biblioteca.repositories.AutorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@service
public class AutorService {
    private final AutorRepository autorRepository;

    public AutorService(AutorRepository autorRepository){
        this.autorRepository = autorRepository
    }

    public Autor cadastrarAutor(Autor autor){
        return autorRepository.save(autor);
    }

    public List<Autor> buscarAutores(){
        return autorRepository.findAll();
    }

    public Autor buscarAutorPorNome(String nome) throws AutorInvalidoException {
        Autor autor = autorRepository.findByNome(nome);
        if(autor == null){
            throw new AutorInvalidoException("Autor não encontrado");
        }
        return autor;
    }

    public String deletarAutor(Long id) throws AutorInvalidoException {
        if(!autorRepository.existsById(id)){
            throw new AutorInvalidoException("Autor não encontrado");
        }
        autorRepository.deleteById(id);
        return "Autor deletado com sucesso!";
    }

    public Autor editarAutor(Long id, Autor autor) throws AutorInvalidoException {
        if (!autorRepository.existsById(id)){
            throw new AutorInvalidoException("Autor não encontrado");
        }
        Autor autorAtualizado = autorRepository.findById(id).get();
        autorAtualizado.setNome(autor.getNome());

        return autorRepository.save(autorAtualizado);
    }
}