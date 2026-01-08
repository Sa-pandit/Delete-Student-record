import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Student {
    public static void main(String[] args) {

        try {
            String MySqlDriver = "com.mysql.cj.jdbc.Driver";
            String MySqlUrl = "jdbc:mysql://localhost:3306/test";
            System.out.println("Connecting to database...");

            Class.forName(MySqlDriver);
            Connection con = DriverManager.getConnection(MySqlUrl, "root", "root");
            PreparedStatement ps = con.prepareStatement("create table if not exists students (Id int ,name varchar(50), age int)");
            int count = ps.executeUpdate();

            PreparedStatement ps2 = con.prepareStatement("DELETE FROM students WHERE ID = 5");
            int count2 = ps2.executeUpdate();

            System.out.println("Deleted the  records from students table");

        }catch (Exception e){
            e.printStackTrace();

        }
    }




}




