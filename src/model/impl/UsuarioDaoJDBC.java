package model.impl;

import com.mysql.cj.protocol.Resultset;
import db.DBExecute;
import db.DbException;
import model.dao.DaoUsersJDBC;
import model.entities.Usuario;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
        PreparedStatement st = null;
        try {
            st = conn.prepareStatement(
                    "DELETE FROM usuarios WHERE id = ?"
            );
            st.setInt(1, id);
            int affectedRows = st.executeUpdate();
            if (affectedRows > 0) {
                System.out.println("Delete concluido com sucesso!");
            }
        } catch (SQLException e){
            throw new DbException("Error: " + e.getMessage());
        }
    }

    @Override
    public Usuario findById(Integer id) {
        PreparedStatement st = null;
        ResultSet rs = null;
        try{
            st = conn.prepareStatement(
                    "SELECT * FROM usuarios WHERE usuarios.id = ?"
            );
            st.setInt(1, id);
            rs = st.executeQuery();
            if (rs.next()){
                Usuario obj = new Usuario();
                obj.setId(rs.getInt("id"));
                obj.setNome(rs.getString("nome_usuario"));
                obj.setEmail(rs.getString("email"));
                obj.setSenha(rs.getString("senha_hash"));
                obj.setDataCadastro(rs.getTimestamp("data_cadastro"));
                return obj;
            }
        } catch (SQLException e){
            throw new DbException("Error: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Usuario> findAll() {
        PreparedStatement st = null;
        ResultSet rs = null;
        try {
            st = conn.prepareStatement(
                    "SELECT * FROM usuarios ORDER BY nome_usuario"
            );
            rs = st.executeQuery();
            List<Usuario> mapaUsuarios = new ArrayList<>();
            while (rs.next()){
                Usuario obj = new Usuario();
                obj.setId(rs.getInt("id"));
                obj.setNome(rs.getString("nome_usuario"));
                obj.setEmail(rs.getString("email"));
                obj.setSenha(rs.getString("senha_hash"));
                obj.setDataCadastro(rs.getTimestamp("data_cadastro"));
                mapaUsuarios.add(obj);
            }
            return mapaUsuarios;
        } catch (SQLException e){
            throw new DbException("Error: " + e.getMessage());
    }
    }
}
