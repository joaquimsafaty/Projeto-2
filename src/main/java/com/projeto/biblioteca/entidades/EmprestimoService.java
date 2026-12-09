package com.kaic.biblioteca.services;

import com.kaic.biblioteca.entities.*;
import com.kaic.biblioteca.enums.StatusEmprestimo;
import com.kaic.biblioteca.enums.StatusLivro;
import com.kaic.biblioteca.enums.StatusMulta;
import com.kaic.biblioteca.exceptions.*;
import com.kaic.biblioteca.repositories.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class EmprestimoService {
    private final EmprestimoRepository emprestimoRepository;
    private final UsuarioRepository usuarioRepository;
    private final LivroRepository livroRepository;
    private final BibliotecarioRepository bibliotecarioRepository;
    private final MultaRepository multaRepository;
    private final MultaService multaService;


    public EmprestimoService(EmprestimoRepository emprestimoRepository, UsuarioRepository usuarioRepository, LivroRepository livroRepository, BibliotecarioRepository bibliotecarioRepository, MultaRepository multaRepository, MultaService multaService) {
        this.emprestimoRepository = emprestimoRepository;
        this.usuarioRepository = usuarioRepository;
        this.livroRepository = livroRepository;
        this.bibliotecarioRepository = bibliotecarioRepository;
        this.multaRepository = multaRepository;
        this.multaService = multaService;
    }

    @Transactional
    public Emprestimo solicitarEmprestimo(Long usuarioID, Long livroID) {
        Usuario usuario = usuarioRepository.findById(usuarioID).orElseThrow(() -> new UsuarioInvalidoException("Usuário não encontrado"));
        Livros livro = livroRepository.findById(livroID).orElseThrow(() -> new LivroInvalidoException("Livro não encontrado"));

        if (multaService.possuiPenalidadeAtiva(usuarioID)) {
            throw new MultaInvalidaException("O usuário está temporariamente impedido de realizar empréstimos");
        }

        limiteEmprestimo(usuarioID);
        validarDisponibilidade(livro);

        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setLivro(livro);
        emprestimo.setUsuario(usuario);
        emprestimo.setStatus(StatusEmprestimo.PENDENTE);
        emprestimo.setDataSolicitacao(LocalDate.now());

        return emprestimoRepository.save(emprestimo);
    }

    public List<Emprestimo> listaEmprestimos(){
        return emprestimoRepository.findAll();
    }

    public Emprestimo buscarEmprestimo(Long id) {
        return emprestimoRepository.findById(id).orElseThrow(() -> new EmprestimoInvalidoException("Empréstimo não encontrado"));
    }

    @Transactional
    public Emprestimo aprovarEmprestimo(Long id, Long bibliotecarioID) {
        Bibliotecario bibliotecario = bibliotecarioRepository.findById(bibliotecarioID).orElseThrow(() -> new BibliotecarioInvalidoException("Bibliotecário não encontrado"));
        Emprestimo emprestimo = buscarEmprestimo(id);

        if (emprestimo.getStatus() != StatusEmprestimo.PENDENTE) {
            throw new EmprestimoInvalidoException("Somente empréstimos pendentes podem ser aprovados");
        }

        Long usuarioID = emprestimo.getUsuario().getId();

        if (multaService.possuiPenalidadeAtiva(usuarioID)) {
            throw new MultaInvalidaException("O usuário está temporariamente impedido de realizar empréstimos");
        }

        limiteEmprestimo(usuarioID);

        Livros livro = emprestimo.getLivro();
        validarDisponibilidade(livro);

        emprestimo.setBibliotecario(bibliotecario);
        emprestimo.setDataAprovacao(LocalDate.now());
        emprestimo.setDataPrevistaDevolucao(LocalDate.now().plusDays(14));
        emprestimo.setStatus(StatusEmprestimo.APROVADO);

        livro.setQuantidadeDisponivel(livro.getQuantidadeDisponivel() - 1);
        atualizarStatusLivro(livro);

        livroRepository.save(livro);
        return emprestimoRepository.save(emprestimo);
    }

    @Transactional
    public Emprestimo recusarEmprestimo(Long id, Long bibliotecarioID) {
        Bibliotecario bibliotecario = bibliotecarioRepository.findById(bibliotecarioID).orElseThrow(() -> new BibliotecarioInvalidoException("Bibliotecário não encontrado"));
        Emprestimo emprestimo = buscarEmprestimo(id);

        if (emprestimo.getStatus() != StatusEmprestimo.PENDENTE) {
            throw new EmprestimoInvalidoException("Somente empréstimos pendentes podem ser recusados");
        }

        emprestimo.setBibliotecario(bibliotecario);
        emprestimo.setStatus(StatusEmprestimo.RECUSADO);

        return emprestimoRepository.save(emprestimo);
    }

    @Transactional
    public Emprestimo devolverEmprestimo(Long id) {
        Emprestimo emprestimo = buscarEmprestimo(id);

        if (emprestimo.getStatus() != StatusEmprestimo.APROVADO) {
            throw new EmprestimoInvalidoException("Somente empréstimos aprovados podem ser devolvidos");
        }

        if (emprestimo.getDataPrevistaDevolucao() == null) {
            throw new EmprestimoInvalidoException("Empréstimo aprovado sem data prevista de devolução");
        }

        LocalDate dataDevolucao = LocalDate.now();
        emprestimo.setDataDevolucao(dataDevolucao);
        emprestimo.setStatus(StatusEmprestimo.FINALIZADO);

        Livros livro = emprestimo.getLivro();
        livro.setQuantidadeDisponivel(livro.getQuantidadeDisponivel() + 1);
        atualizarStatusLivro(livro);
        livroRepository.save(livro);

        if (dataDevolucao.isAfter(emprestimo.getDataPrevistaDevolucao())) {
            multaService.aplicarMulta(id);
        }

        return emprestimoRepository.save(emprestimo);
    }

    public void limiteEmprestimo(Long usuarioID) {
        Long contador = emprestimoRepository.countByUsuarioIdAndStatusIn(
                usuarioID,
                List.of(StatusEmprestimo.PENDENTE, StatusEmprestimo.APROVADO)
        );

        if (contador >= 3) {
            throw new EmprestimoInvalidoException("O usuário já atingiu o limite de três empréstimos ativos");
        }
    }

    private void validarDisponibilidade(Livros livro) {
        if (livro.getQuantidadeDisponivel() <= 0 || livro.getStatus() == StatusLivro.NAO_DISPONIVEL) {
            throw new LivroInvalidoException("Livro não disponível");
        }
    }

    private void atualizarStatusLivro(Livros livro) {
        if (livro.getQuantidadeDisponivel() > 0) {
            livro.setStatus(StatusLivro.DISPONIVEL);
        } else {
            livro.setStatus(StatusLivro.NAO_DISPONIVEL);
        }
    }

}
