package com.medpro.medpro.model.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.medpro.medpro.enums.MotivoCancelamento;
import com.medpro.medpro.model.entity.Consulta;

public record DadosListagemConsulta(Long id, String paciente, String medico,
        @JsonFormat(pattern = "dd/MM/yyyy HH:mm") LocalDateTime data,
        boolean cancelada, MotivoCancelamento motivoCancelamento) {

    public DadosListagemConsulta(Consulta c) {
        this(c.getId(), c.getPaciente().getNome(), c.getMedico().getNome(), c.getData(),
                c.isCancelada(), c.getMotivoCancelamento());
    }
}
