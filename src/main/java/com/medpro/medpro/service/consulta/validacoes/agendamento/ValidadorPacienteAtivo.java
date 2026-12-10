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
public class ValidadorPacienteAtivo implements ValidadorAgendamentoDeConsulta {
    private final PacienteRepository repository;

    public ValidadorPacienteAtivo(PacienteRepository repository) {
        this.repository = repository;
    }

    public void validar(DadosAgendamentoConsulta dados) {
        if (!Boolean.TRUE.equals(repository.findAtivoById(dados.idPaciente()))) {
            throw new ValidacaoException("Consulta não pode ser agendada com paciente inativo");
        }
    }
}
