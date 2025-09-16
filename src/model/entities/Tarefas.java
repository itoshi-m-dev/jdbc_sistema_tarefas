package model.entities;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Objects;

public class Tarefas {
    private Integer id;
    private String titulo;
    private String descricao;
    private Timestamp prazo;
    private PrioridadeTarefa prioridade;
    private StatusTarefa status;
    private Timestamp data_criacao;
    private Timestamp data_alteracao;

    private Usuario criado_por_usuario;

    public Tarefas(){};

    public Tarefas(Integer id,
                   String titulo,
                   String descricao,
                   Timestamp prazo,
                   PrioridadeTarefa prioridade,
                   StatusTarefa status,
                   Timestamp data_criacao, Timestamp data_alteracao, Usuario criado_por_usuario) {

        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.prazo = prazo;
        this.prioridade = prioridade;
        this.status = status;
        this.data_criacao = data_criacao;
        this.data_alteracao = data_alteracao;
        this.criado_por_usuario = criado_por_usuario;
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

    public Timestamp getData_alteracao() {
        return data_alteracao;
    }

    public void setData_alteracao(Timestamp data_alteracao) {
        this.data_alteracao = data_alteracao;
    }

    public Timestamp getData_criacao() {
        return data_criacao;
    }

    public void setData_criacao(Timestamp data_criacao) {
        this.data_criacao = data_criacao;
    }

    public Timestamp getPrazo() {
        return prazo;
    }

    public void setPrazo(Timestamp prazo) {
        this.prazo = prazo;
    }

    public Usuario getCriado_por_usuario() {
        return criado_por_usuario;
    }

    public void setCriado_por_usuario(Usuario criado_por_usuario) {
        this.criado_por_usuario = criado_por_usuario;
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

    @Override
    public String toString() {
        return "Tarefas{" +
                "criado_por_usuario=" + criado_por_usuario +
                ", id=" + id +
                ", titulo='" + titulo + '\'' +
                ", descricao='" + descricao + '\'' +
                ", prazo=" + prazo +
                ", prioridade=" + prioridade +
                ", status=" + status +
                ", data_criacao=" + data_criacao +
                ", data_alteracao=" + data_alteracao +
                '}';
    }


}
