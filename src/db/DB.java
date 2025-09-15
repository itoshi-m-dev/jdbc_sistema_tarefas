package db;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DB {

    public static Connection conn;

    public static Connection getConnection(){
        try {
            Properties prop = loadProperties();
            String url = prop.getProperty("dburl");
            conn = DriverManager.getConnection(url,prop);
            return conn;
        } catch (SQLException e) {
            throw new DbException(e.getMessage());
        }
    }

    public static void closeConnection(Connection conn){
        try {
            conn.close();
        } catch (SQLException e) {
            throw new DbException(e.getMessage());
        }
    }


    public static Properties loadProperties(){
        try (FileInputStream fis = new FileInputStream("db.properties")) {
            Properties prop = new Properties();
            prop.load(fis);
            return prop;
        } catch (IOException e){
            throw new DbException(e.getMessage());
        }
    }
}
