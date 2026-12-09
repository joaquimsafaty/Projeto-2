package com.kaic.biblioteca.services;

import com.kaic.biblioteca.entities.Emprestimo;
import com.kaic.biblioteca.entities.Multa;
import com.kaic.biblioteca.enums.StatusMulta;
import com.kaic.biblioteca.exceptions.EmprestimoInvalidoException;
import com.kaic.biblioteca.exceptions.MultaInvalidaException;
import com.kaic.biblioteca.repositories.EmprestimoRepository;
import com.kaic.biblioteca.repositories.MultaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class MultaService {
    private final MultaRepository multaRepository;
    private final EmprestimoRepository emprestimoRepository;

    public MultaService(MultaRepository multaRepository, EmprestimoRepository emprestimoRepository) {
        this.multaRepository = multaRepository;
        this.emprestimoRepository = emprestimoRepository;
    }

    public List<Multa> listarMultas() {
        return multaRepository.findAll();
    }

    public Multa buscarMultaPorId(Long id) {
        return multaRepository.findById(id).orElseThrow(()-> new MultaInvalidaException("Multa não encontrada"));
    }

    public String removerMulta(Long id) {
        if(!multaRepository.existsById(id)){
            throw new MultaInvalidaException("Multa não encontrada");
        }
         multaRepository.deleteById(id);
         return "Multa deletada com sucesso";
    }

    @Transactional
    public Multa aplicarMulta(Long emprestimoID) {
        Emprestimo emprestimo = emprestimoRepository.findById(emprestimoID).orElseThrow(() -> new EmprestimoInvalidoException("Empréstimo não encontrado"));

        if (emprestimo.getDataDevolucao() == null || emprestimo.getDataPrevistaDevolucao() == null || !emprestimo.getDataDevolucao().isAfter(emprestimo.getDataPrevistaDevolucao())) {
            throw new MultaInvalidaException("Não é possível aplicar penalidade: o empréstimo não foi devolvido com atraso");
        }

        if (multaRepository.existsByEmprestimo_Id(emprestimoID)) {
            throw new MultaInvalidaException("Este empréstimo já possui uma penalidade");
        }

        Multa multa = new Multa();
        multa.setDataAplicacao(emprestimo.getDataDevolucao());
        multa.setDataExpiracao(emprestimo.getDataDevolucao().plusDays(14));
        multa.setStatus(StatusMulta.PENDENTE);
        multa.setEmprestimo(emprestimo);

        emprestimo.setMulta(multa);
        return multaRepository.save(multa);
    }

    public boolean possuiPenalidadeAtiva(Long usuarioID) {
        return multaRepository.existsByEmprestimo_Usuario_IdAndDataExpiracaoAfter(usuarioID, LocalDate.now());
    }






}
