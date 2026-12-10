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

// Clínica abre de segunda a sábado, das 07:00 às 19:00
@Component
public class ValidadorHorarioFuncionamentoClinica implements ValidadorAgendamentoDeConsulta {
    public void validar(DadosAgendamentoConsulta dados) {
        var data = dados.data();
        var domingo = data.getDayOfWeek() == DayOfWeek.SUNDAY;
        var antesDaAbertura = data.getHour() < 7;
        var depoisDoFechamento = data.getHour() >= 19;
        if (domingo || antesDaAbertura || depoisDoFechamento) {
            throw new ValidacaoException("Consulta fora do horário de funcionamento da clínica (segunda a sábado, 07:00 às 19:00)");
        }
    }
}
