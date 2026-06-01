package jdbc;

import java.sql.*;

public class JdbcCon {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String pass = "9078";

        String sql = """
            CREATE TABLE users (
                id INT PRIMARY KEY AUTO_INCREMENT,
                name VARCHAR(100) NOT NULL,
                email VARCHAR(100) UNIQUE,
                password VARCHAR(100)
            )
        """;

        try (
                Connection con = DriverManager.getConnection(url, user, pass);
                Statement stmt = con.createStatement()
        ) {
            stmt.execute(sql);   // 👈 DDL
            System.out.println("Table created successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



//try{
//        Class.forName("com.mysql.cj.jdbc.Driver");
//        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb","root","9078");
//        System.out.println("✅ Connected to Database!");
//
////            String sql1 = "INSERT INTO student(name,age) VALUES (?,?)";
////            PreparedStatement psi = con.prepareStatement(sql1);
////
////            psi.setString(1,"sandeep");
////            psi.setInt(2,22);
////            int row1 = psi.executeUpdate();
////
////            psi.setString(1,"sipun");
////            psi.setInt(2,23);
////            int row2 = psi.executeUpdate();
////
////            psi.setString(1,"sipun");
////            psi.setInt(2,23);
////            int row3 = psi.executeUpdate();
////
////            System.out.println("\\nInserted rows: "+(row1+row2+row3));
////            Statement st = con.createStatement();
////
////            String sql2 = "SELECT * FROM STUDENT";
////            ResultSet rs = st.executeQuery(sql2);
////
////            while (rs.next()){
////                System.out.println(rs.getInt("id")+ " | " + rs.getString("name")+" | "+ rs.getInt("age"));
////            }
//
//        String sql2 = "SELECT * FROM STUDENT WHERE AGE = ?";
//        PreparedStatement ps = con.prepareStatement(sql2);
//        ps.setInt(1,23);
//        ResultSet rs = ps.executeQuery();
//
//        while (rs.next()){
//        System.out.println(rs.getInt("id")+ " | " + rs.getString("name")+" | "+ rs.getInt("age"));
//        }
//
//
//
//
//
//        } catch (Exception e){
//        e.printStackTrace();
//        }