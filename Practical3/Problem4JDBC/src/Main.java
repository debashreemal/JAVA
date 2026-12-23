package Problem4JDBC.src;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        try(Connection con = DBConnection.getConnection()){
            System.out.println("Connected!");
        } catch(SQLException e){
            System.out.println("Failed: " + e.getMessage());
        }
    }
}
