package com.projeto.biblioteca.services;

import com.projeto.biblioteca.entities.Autor;
import com.projeto.biblioteca.entities.Livros;
import com.projeto.biblioteca.enums.StatusLivro;
import com.projeto.biblioteca.exceptions.AutorInvalidoException;
import com.projeto.biblioteca.exceptions.LivroInvalidoException;
import com.projeto.biblioteca.repositories.AutorRepository;
import com.projeto.biblioteca.repositories.LivroRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class LivroService {
    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;

    public LivroService(LivroRepository livroRepository, AutorRepository autorRepository) {
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
    }

    @Transactional
    public Livros cadastrarLivro(Livros livro) {
        validarQuantidade(livro.getQuantidade());
        associarAutoresExistentes(livro);
        livro.setQuantidadeDisponivel(livro.getQuantidade());
        atualizarStatus(livro);
        return livroRepository.save(livro);
    }

    public Livros buscarLivros(Long id) throws LivroInvalidoException {
        return livroRepository.findById(id).orElseThrow(() -> new LivroInvalidoException("Livro não encontrado"));
    }

    @Transactional
    public Livros atualizarLivro(Long id, Livros livro) {
        Livros livroAtualizado = buscarLivros(id);
        validarQuantidade(livro.getQuantidade());
        int exemplaresEmprestados = livroAtualizado.getQuantidade() - livroAtualizado.getQuantidadeDisponivel();
        if (livro.getQuantidade() < exemplaresEmprestados) {throw new LivroInvalidoException("A quantidade total não pode ser menor que a quantidade de exemplares emprestados");
        }

        livroAtualizado.setTitulo(livro.getTitulo());
        livroAtualizado.setIsbn(livro.getIsbn());
        livroAtualizado.setAnoPublicacao(livro.getAnoPublicacao());
        livroAtualizado.setQuantidade(livro.getQuantidade());
        livroAtualizado.setQuantidadeDisponivel(livro.getQuantidade() - exemplaresEmprestados);

        associarAutoresExistentes(livro);
        livroAtualizado.setAutores(livro.getAutores());

        atualizarStatus(livroAtualizado);
        return livroRepository.save(livroAtualizado);
    }

    public String removerLivro(Long id) {
        Livros livro = buscarLivros(id);
        if (!livro.getEmprestimos().isEmpty()) {
            throw new LivroInvalidoException("Não é possível remover um livro que possui histórico de empréstimos");
        }
        livroRepository.delete(livro);
        return "Livro removido com sucesso";
    }

    public List<Livros> listarLivros(){
        return livroRepository.findAll();
    }

    public List<Livros> listarLivrosDisponives(){
        return livroRepository.findByStatus(StatusLivro.DISPONIVEL);
    }

    private void associarAutoresExistentes(Livros livro) {
        if (livro.getAutores() == null || livro.getAutores().isEmpty()) {
            livro.setAutores(new ArrayList<>());
            return;
        }

        List<Autor> autores = livro.getAutores().stream().map(autor -> {
            if (autor.getId() == null) {
                throw new AutorInvalidoException("Informe o ID de um autor já cadastrado");
            }
            return autorRepository.findById(autor.getId())
                    .orElseThrow(() -> new AutorInvalidoException("Autor não encontrado: " + autor.getId()));}).distinct().toList();

        livro.setAutores(new ArrayList<>(autores));
    }

    private void validarQuantidade(int quantidade) {
        if (quantidade < 0) {
            throw new LivroInvalidoException("A quantidade de livros não pode ser negativa");
        }
    }

    private void atualizarStatus(Livros livro) {
        if (livro.getQuantidadeDisponivel() > 0) {
            livro.setStatus(StatusLivro.DISPONIVEL);
        } else {
            livro.setStatus(StatusLivro.NAO_DISPONIVEL);
        }
    }
}