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

// Médico não pode ter duas consultas no mesmo horário (cada uma dura 1 hora)
@Component
public class ValidadorMedicoComOutraConsultaNoMesmoHorario implements ValidadorAgendamentoDeConsulta {
    private final ConsultaRepository repository;

    public ValidadorMedicoComOutraConsultaNoMesmoHorario(ConsultaRepository repository) {
        this.repository = repository;
    }

    public void validar(DadosAgendamentoConsulta dados) {
        if (dados.idMedico() == null) {
            return; // a escolha automática já busca médico livre
        }
        var duracao = ValidadorDuracaoConsulta.DURACAO;
        var ocupado = repository.existsByMedicoIdAndDataGreaterThanAndDataLessThanAndMotivoCancelamentoIsNull(
                dados.idMedico(), dados.data().minus(duracao), dados.data().plus(duracao));
        if (ocupado) {
            throw new ValidacaoException("Médico já possui outra consulta agendada nesse horário");
        }
    }
}
