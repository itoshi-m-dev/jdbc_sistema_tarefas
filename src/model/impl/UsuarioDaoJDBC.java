package model.impl;

import db.DBExecute;
import db.DbException;
import model.dao.DaoUsersJDBC;
import model.entities.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class UsuarioDaoJDBC implements DaoUsersJDBC {
    public Connection conn;

    public UsuarioDaoJDBC(Connection conn){
        this.conn=conn;
    }

    @Override
    public void insert(Usuario obj) {
        PreparedStatement st = null;
        try {
            st = conn.prepareStatement(
                    "INSERT INTO usuarios (nome_usuario, email, senha_hash, data_cadastro) "
                    + "VALUES (?,?,?,?)", Statement.RETURN_GENERATED_KEYS
            );
            st.setString(1,obj.getNome());
            st.setString(2, obj.getEmail());
            st.setString(3, obj.getSenha());
            st.setTimestamp(4, new java.sql.Timestamp(System.currentTimeMillis()));

            int rowsAffected = st.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Rows affected: " + rowsAffected);
                System.out.println("Insert concluido com sucesso!");
            }
            else {
                throw new DBExecute("Erro: Nenhuma linha inserida.");
            }
        } catch (SQLException e){
            throw new DbException("Error: " + e.getMessage());
        }

    }

    @Override
    public void update(Usuario obj) {
        PreparedStatement st = null;
        try {
            st = conn.prepareStatement(
                    "UPDATE usuarios SET nome_usuario = ? WHERE id = ?"
            );
            st.setString(1, obj.getNome());
            st.setInt(2, obj.getId());

            int affectedRows = st.executeUpdate();
            if (affectedRows > 0) {
                System.out.println("Update concluido com sucesso! ");
            }
        } catch (SQLException e){
            throw new DbException("Error: " + e.getMessage());
        }



    }

    @Override
    public void deleteById(Integer id) {

    }

    @Override
    public Usuario findById(Integer id) {
        return null;
    }

    @Override
    public List<Usuario> findAll() {
        return List.of();
    }
}
