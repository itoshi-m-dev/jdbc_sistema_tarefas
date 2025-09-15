package model.entities;

import java.time.LocalDateTime;
import java.util.Objects;

public class Tarefas {
    private Integer id;
    private String titulo;
    private String descricao;
    private LocalDateTime prazo;
    private PrioridadeTarefa prioridade;
    private StatusTarefa status;
    private LocalDateTime data_criacao;
    private LocalDateTime data_alteracao;

    public Tarefas(){};

    public Tarefas(Integer id,
                   String titulo,
                   String descricao,
                   LocalDateTime prazo,
                   PrioridadeTarefa prioridade,
                   StatusTarefa status,
                   LocalDateTime data_criacao, LocalDateTime data_alteracao) {

        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.prazo = prazo;
        this.prioridade = prioridade;
        this.status = status;
        this.data_criacao = data_criacao;
        this.data_alteracao = data_alteracao;
    }

    public LocalDateTime getData_alteracao() {
        return data_alteracao;
    }

    public void setData_alteracao(LocalDateTime data_alteracao) {
        this.data_alteracao = data_alteracao;
    }

    public LocalDateTime getData_criacao() {
        return data_criacao;
    }

    public void setData_criacao(LocalDateTime data_criacao) {
        this.data_criacao = data_criacao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDateTime getPrazo() {
        return prazo;
    }

    public void setPrazo(LocalDateTime prazo) {
        this.prazo = prazo;
    }

    public PrioridadeTarefa getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(PrioridadeTarefa prioridade) {
        this.prioridade = prioridade;
    }

    public StatusTarefa getStatus() {
        return status;
    }

    public void setStatus(StatusTarefa status) {
        this.status = status;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Tarefas tarefas = (Tarefas) o;
        return Objects.equals(id, tarefas.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }


}
