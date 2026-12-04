package br.com.fatec.model;

import br.com.fatec.exception.ValidacaoException;

public class Solicitacao extends Registro implements Validavel {
    private Solicitante solicitante;
    private String titulo;
    private String categoria;
    private String prioridade;
    private String status = "Aberta";

    public Solicitacao() { }

    @Override
    public void validar() throws ValidacaoException {
        if (solicitante == null || vazio(solicitante.getNome()) || vazio(solicitante.getEmail())
                || vazio(titulo) || vazio(categoria) || vazio(prioridade)) {
            throw new ValidacaoException("Preencha todos os campos.");
        }
        if (!solicitante.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new ValidacaoException("Informe um e-mail válido.");
        }
    }

    private boolean vazio(String valor) { return valor == null || valor.trim().isEmpty(); }

    public Solicitante getSolicitante() { return solicitante; }
    public void setSolicitante(Solicitante solicitante) { this.solicitante = solicitante; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public String getPrioridade() { return prioridade; }
    public void setPrioridade(String prioridade) { this.prioridade = prioridade; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
