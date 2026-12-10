package com.medpro.medpro.model.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

// idMedico é opcional: sem ele, a API escolhe um médico livre ao acaso
public record DadosAgendamentoConsulta(
        Long idMedico,
        @NotNull Long idPaciente,
        @NotNull @Future @JsonFormat(pattern = "dd/MM/yyyy HH:mm") LocalDateTime data) {
}
