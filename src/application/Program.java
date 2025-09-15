package application;

import db.DB;
import model.dao.DaoFactory;
import model.dao.DaoUsersJDBC;
import model.entities.Usuario;

import java.sql.Connection;
import java.sql.Timestamp;

public class Program {
    public static void main(String[] args) {
        DaoUsersJDBC daoFactoryUser= DaoFactory.createUsuarioDao();
        daoFactoryUser.insert(new Usuario(1, "Eduarda", "duda@gmail.com", "duda@0406", new Timestamp(System.currentTimeMillis())));



    }



}
