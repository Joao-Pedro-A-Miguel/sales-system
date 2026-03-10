package connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexaoDB {
    private static final String URL = "jdbc:mysql://localhost:3308/salesSystem";
    private static final String USER = "root";
    private static final String PASSWORD = "sales1234";


    public static Connection connection(){
        try {
             Connection conn = DriverManager.getConnection(URL,USER,PASSWORD);
             return conn;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
