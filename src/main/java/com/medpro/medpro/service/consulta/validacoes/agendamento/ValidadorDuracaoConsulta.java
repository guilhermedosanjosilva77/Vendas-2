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

// Toda consulta dura 1 hora e precisa terminar até as 19:00
@Component
public class ValidadorDuracaoConsulta implements ValidadorAgendamentoDeConsulta {
    public static final Duration DURACAO = Duration.ofHours(1);

    public void validar(DadosAgendamentoConsulta dados) {
        var fim = dados.data().plus(DURACAO);
        var fechamento = dados.data().toLocalDate().atTime(19, 0);
        if (fim.isAfter(fechamento)) {
            throw new ValidacaoException("A consulta dura 1 hora e precisa terminar até as 19:00");
        }
    }
}
