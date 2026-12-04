package br.com.fatec.model;

import br.com.fatec.exception.ValidacaoException;

public interface Validavel {
    void validar() throws ValidacaoException;
}
