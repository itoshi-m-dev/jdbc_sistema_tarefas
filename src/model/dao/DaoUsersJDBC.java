package model.dao;

import model.entities.Usuario;

import java.util.List;

public interface DaoUsersJDBC {
    void insert(Usuario obj);
    void update(Usuario obj);
    void deleteById(Integer id);
    Usuario findById(Integer id);
    List<Usuario> findAll();
}
