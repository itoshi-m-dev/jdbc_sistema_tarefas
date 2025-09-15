package model.dao;

import model.entities.StatusTarefa;
import model.entities.Tarefas;
import model.entities.Usuario;

import java.util.List;

public interface DaoTarefasJDBC {
    void insert(Tarefas obj);
    void deleteById(Integer Id);
    void update(Tarefas obj);
    Tarefas findById(Integer id);
    List<Tarefas> findAll();
    List<Tarefas> findByUsuario(Usuario usuario);
    List<Tarefas> findByStatus(StatusTarefa status);
}
