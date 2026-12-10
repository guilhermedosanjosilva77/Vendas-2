package com.medpro.medpro.infra.exception;

// Violação de regra de negócio: vira 400 com {"mensagem": "..."}
public class ValidacaoException extends RuntimeException {
    public ValidacaoException(String mensagem) {
        super(mensagem);
    }
}
