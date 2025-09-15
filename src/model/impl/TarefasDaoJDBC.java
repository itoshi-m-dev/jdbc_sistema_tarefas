package model.impl;

import db.DB;
import model.dao.DaoTarefasJDBC;
import model.entities.StatusTarefa;
import model.entities.Tarefas;
import model.entities.Usuario;

import java.sql.Connection;
import java.util.List;

public class TarefasDaoJDBC implements DaoTarefasJDBC {
    public Connection conn;

    public TarefasDaoJDBC(Connection conn){
        this.conn=conn;
    }


    @Override
    public void insert(Tarefas obj) {

    }

    @Override
    public void deleteById(Integer Id) {

    }

    @Override
    public void update(Tarefas obj) {

    }

    @Override
    public Tarefas findById(Integer id) {
        return null;
    }

    @Override
    public List<Tarefas> findAll() {
        return List.of();
    }

    @Override
    public List<Tarefas> findByUsuario(Usuario usuario) {
        return List.of();
    }

    @Override
    public List<Tarefas> findByStatus(StatusTarefa status) {
        return List.of();
    }
}
