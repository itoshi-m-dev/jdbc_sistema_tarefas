package application;

import db.DB;
import model.dao.DaoFactory;
import model.dao.DaoUsersJDBC;
import model.entities.Tarefas;
import model.entities.Usuario;

import java.sql.Connection;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

public class Program {
    public static void main(String[] args) {
        DaoUsersJDBC daoFactoryUser= DaoFactory.createUsuarioDao();

        System.out.println("======= test1 insert ========");
        daoFactoryUser.insert(new Usuario(1, "Eduarda", "duda@gmail.com", "duda@0406", new Timestamp(System.currentTimeMillis())));
        System.out.println("------------------------------");


        System.out.println("======= test2 update ========");
        daoFactoryUser.update(new Usuario(1, "Jair Bolsonaro", "bolsonaromito@gmail.com", "bolsomito22", new Timestamp(System.currentTimeMillis())));
        System.out.println("------------------------------");

        System.out.println("======= test3 delete ========");
        daoFactoryUser.deleteById(6);
        System.out.println("------------------------------");


        System.out.println("======= test3 delete ========");
        daoFactoryUser.deleteById(6);
        System.out.println("------------------------------");

        System.out.println("======= test4 findById========");
        System.out.println(daoFactoryUser.findById(7));
        System.out.println("------------------------------");

        System.out.println("======= test5 findAll========");
       List<Usuario> list= daoFactoryUser.findAll();
      for (Usuario usuario : list) {
          System.out.println(usuario);
      }

        System.out.println("------------------------------");





    }



}
