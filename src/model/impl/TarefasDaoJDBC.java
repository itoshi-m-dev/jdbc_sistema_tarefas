package model.impl;

import db.DB;
import db.DbException;
import model.dao.DaoTarefasJDBC;
import model.entities.StatusTarefa;
import model.entities.Tarefas;
import model.entities.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class TarefasDaoJDBC implements DaoTarefasJDBC {
    public Connection conn;

    public TarefasDaoJDBC(Connection conn){
        this.conn=conn;
    }


    @Override
    public void insert(Tarefas obj) {
        PreparedStatement st = null;
        try {
            st = conn.prepareStatement(
                    "INSERT INTO tarefas (titulo, descricao, prazo, prioridade, stats, data_criacao, data_atualizacao, criado_por_usuario_id) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)"
            );
            st.setString(1, obj.getTitulo());
            st.setString(2, obj.getDescricao());
            st.setTimestamp(3, obj.getPrazo());
            st.setString(4, obj.getPrioridade().name().toLowerCase());
            st.setString(5, obj.getStatus().name().toLowerCase());
            st.setTimestamp(6, obj.getData_criacao());
            st.setTimestamp(7, obj.getData_alteracao());
            st.setInt(8, obj.getCriado_por_usuario().getId());

            int affectedRows = st.executeUpdate();
            if (affectedRows > 0) {
                System.out.println("inserido com sucesso");
            }
        } catch (SQLException e){
            e.printStackTrace();
        }

    }

    @Override
    public void deleteById(Integer id) {
        PreparedStatement st = null;
        try {
            st = conn.prepareStatement("delete from tarefas where tarefasId = ? ");
            st.setInt(1, id);

            int rowsAffected = st.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Usuario com id: " + id + " deletado com sucesso");
            }
        } catch (SQLException e){
            throw new DbException(e.getMessage());
        }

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
