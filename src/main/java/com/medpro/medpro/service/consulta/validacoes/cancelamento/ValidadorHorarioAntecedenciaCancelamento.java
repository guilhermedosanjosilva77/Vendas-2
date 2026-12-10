package com.medpro.medpro.service.consulta.validacoes.cancelamento;

import java.time.Duration;
import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.medpro.medpro.infra.exception.ValidacaoException;
import com.medpro.medpro.model.dto.DadosCancelamentoConsulta;
import com.medpro.medpro.repository.ConsultaRepository;

// Cancelamento só com no mínimo 24 horas de antecedência
@Component
public class ValidadorHorarioAntecedenciaCancelamento implements ValidadorCancelamentoDeConsulta {
    private final ConsultaRepository repository;

    public ValidadorHorarioAntecedenciaCancelamento(ConsultaRepository repository) {
        this.repository = repository;
    }

    public void validar(DadosCancelamentoConsulta dados) {
        var consulta = repository.getReferenceById(dados.idConsulta());
        var horas = Duration.between(LocalDateTime.now(), consulta.getData()).toHours();
        if (horas < 24) {
            throw new ValidacaoException("Consulta só pode ser cancelada com antecedência mínima de 24 horas");
        }
    }
}
