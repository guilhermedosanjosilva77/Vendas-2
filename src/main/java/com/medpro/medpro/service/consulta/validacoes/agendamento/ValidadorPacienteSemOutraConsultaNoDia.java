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

// No máximo uma consulta por paciente no mesmo dia
@Component
public class ValidadorPacienteSemOutraConsultaNoDia implements ValidadorAgendamentoDeConsulta {
    private final ConsultaRepository repository;

    public ValidadorPacienteSemOutraConsultaNoDia(ConsultaRepository repository) {
        this.repository = repository;
    }

    public void validar(DadosAgendamentoConsulta dados) {
        var dia = dados.data().toLocalDate();
        var ocupado = repository.existsByPacienteIdAndDataBetweenAndMotivoCancelamentoIsNull(
                dados.idPaciente(), dia.atStartOfDay(), dia.atTime(23, 59, 59));
        if (ocupado) {
            throw new ValidacaoException("Paciente já possui uma consulta agendada nesse dia");
        }
    }
}
