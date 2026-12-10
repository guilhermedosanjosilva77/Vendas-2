package com.medpro.medpro.service.consulta.validacoes.cancelamento;

import com.medpro.medpro.model.dto.DadosCancelamentoConsulta;

public interface ValidadorCancelamentoDeConsulta {
    void validar(DadosCancelamentoConsulta dados);
}
