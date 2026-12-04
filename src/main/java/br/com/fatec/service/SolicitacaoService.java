package br.com.fatec.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import br.com.fatec.model.Solicitacao;
import br.com.fatec.model.Validavel;
import br.com.fatec.exception.ValidacaoException;

public class SolicitacaoService {
    private static final List<Solicitacao> SOLICITACOES = new ArrayList<Solicitacao>();
    private static int proximoId = 1;

    public synchronized void cadastrar(Solicitacao solicitacao) throws ValidacaoException {
        // Polimorfismo: a regra de validação é chamada pela interface.
        validarRegistro(solicitacao);
        solicitacao.setId(proximoId++);
        SOLICITACOES.add(solicitacao);
    }

    private void validarRegistro(Validavel item) throws ValidacaoException {
        item.validar();
    }

    public List<Solicitacao> listar() {
        return Collections.unmodifiableList(new ArrayList<Solicitacao>(SOLICITACOES));
    }
}
