package model.dao;

import db.DB;
import model.impl.TarefasDaoJDBC;
import model.impl.UsuarioDaoJDBC;

public class DaoFactory {

    public static DaoUsersJDBC createUsuarioDao(){
        return new UsuarioDaoJDBC(DB.getConnection());
    }

    public static DaoTarefasJDBC createTarefasDao(){
        return new TarefasDaoJDBC(DB.getConnection());
    }

}
