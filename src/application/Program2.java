package application;

import model.dao.DaoFactory;
import model.dao.DaoTarefasJDBC;
import model.entities.PrioridadeTarefa;
import model.entities.StatusTarefa;
import model.entities.Tarefas;
import model.entities.Usuario;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Program2 {
    public static void main(String[] args) {
        DaoTarefasJDBC factory = DaoFactory.createTarefasDao();
        Timestamp agora = new Timestamp(System.currentTimeMillis());
        System.out.println("============= test1 insert ==============");
        Tarefas tf1 = new Tarefas( "estudar java", "todos os dias", agora, PrioridadeTarefa.BAIXA, StatusTarefa.CONCLUIDA,
                agora, agora, new Usuario(1, "Emanuel", "emanuelmellina@gmail.com", "123456", new Timestamp(System.currentTimeMillis())));
        factory.insert(tf1);

        System.out.println("============= test2 delete ==============");
        factory.deleteById(2);


    }
}
