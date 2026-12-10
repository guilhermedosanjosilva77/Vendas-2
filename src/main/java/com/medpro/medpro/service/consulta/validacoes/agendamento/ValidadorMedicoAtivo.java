package com.medpro.medpro.service.consulta.validacoes.agendamento;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.DayOfWeek;

import org.springframework.stereotype.Component;

import com.medpro.medpro.infra.exception.ValidacaoException;
import com.medpro.medpro.model.dto.DadosAgendamentoConsulta;
import com.medpro.medpro.repository.ConsultaRepository;
import com.medpro.medpro.repository.MedicoRepository;
import com.medpro.medpro.repository.PacienteRepository;

@Component
public class ValidadorMedicoAtivo implements ValidadorAgendamentoDeConsulta {
    private final MedicoRepository repository;

    public ValidadorMedicoAtivo(MedicoRepository repository) {
        this.repository = repository;
    }

    public void validar(DadosAgendamentoConsulta dados) {
        if (dados.idMedico() == null) {
            return; // médico será escolhido entre os ativos
        }
        if (!Boolean.TRUE.equals(repository.findAtivoById(dados.idMedico()))) {
            throw new ValidacaoException("Consulta não pode ser agendada com médico inativo");
        }
    }
}
