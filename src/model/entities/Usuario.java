package model.entities;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Objects;

public class Usuario {
    private Integer id;
    private String nome;
    private String email;
    private String senha;
    private Timestamp dataCadastro;
    private Tarefas tarefas;

    public Usuario(){};

    public Usuario(Integer id, String nome, String email, String senha, Timestamp dataCadastro,  Tarefas tarefas) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.dataCadastro = dataCadastro;
        this.tarefas = tarefas;


    }

    public Usuario(Integer id, String nome, String email, String senha, Timestamp dataCadastro) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.dataCadastro = dataCadastro;

    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public Timestamp getDataCadastro() {
        return dataCadastro;
    }
    public void setDataCadastro(Timestamp dataCadastro) {
        this.dataCadastro = dataCadastro;
        
    }

    public Tarefas getTarefas() {
        return tarefas;

    }
    public void setTarefas(Tarefas tarefas) {
        this.tarefas = tarefas;
    }



    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Usuario usuario = (Usuario) o;
        return Objects.equals(id, usuario.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "dataCadastro=" + dataCadastro +
                ", id=" + id +
                ", nome='" + nome + '\'' +
                ", email='" + email + '\'' +
                ", senha='" + senha + '\'' +
                ", tarefas=" + tarefas +
                '}';
    }
}
