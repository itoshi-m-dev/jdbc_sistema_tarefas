package model.impl;

import db.DB;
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
                    "INSERT INTO tarefas (tarefasId, titulo, descricao, prazo, prioridade, stats, data_criacao, data_atualizacao, criado_por_usuario_id) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)"
            );
            st.setInt(1,obj.getId());
            st.setString(2, obj.getTitulo());
            st.setString(3, obj.getDescricao());
            st.setTimestamp(4, obj.getPrazo());
            st.setString(5, obj.getPrioridade().name().toLowerCase());
            st.setString(6, obj.getStatus().name().toLowerCase());
            st.setTimestamp(7, obj.getData_criacao());
            st.setTimestamp(8, obj.getData_alteracao());
            st.setInt(9, obj.getCriado_por_usuario().getId());

            int affectedRows = st.executeUpdate();
            if (affectedRows > 0) {
                System.out.println("inserido com sucesso");
            }
        } catch (SQLException e){
            e.printStackTrace();
        }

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
