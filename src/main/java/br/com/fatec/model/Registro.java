package br.com.fatec.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Registro {
    private int id;
    private LocalDateTime dataCriacao;

    public Registro() { this.dataCriacao = LocalDateTime.now(); }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }
    public String getDataFormatada() {
        return dataCriacao == null ? "" : dataCriacao.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }
}
