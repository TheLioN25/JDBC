package org.example;

import com.mysql.cj.x.protobuf.MysqlxCrud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/parqueadero";
        String user = "root";
        String password = "MySQL@2530.";

        try {
            Connection conn = DriverManager.getConnection(url,user,password);
/*
            String insertQuery = "insert into usuario (id, nombre, tipo_documento, documento, fecha) values ('11', 'Christopher Nolan', 'C.C', '111254387695136', '2026-04-26 16:01:01')";
            int rowsAffected = conn.createStatement().executeUpdate(insertQuery);
            if (rowsAffected > 0) {
                System.out.println(rowsAffected + " rows affected");
                ResultSet rs = conn.createStatement().executeQuery("select * from usuario");
                while (rs.next()) {
                    System.out.println(rs.getString("nombre"));
                    System.out.println(rs.getString("documento"));
                    System.out.println(" ");
                }
            }

            String updateQuery = "Update usuario SET nombre = 'Juan Ochoa', documento = '11132654789' WHERE id = 11";
            int rowsUpdated = conn.createStatement().executeUpdate(updateQuery);
            if (rowsUpdated > 0) {
                System.out.println(rowsUpdated + " rows updated");
                ResultSet rs = conn.createStatement().executeQuery("select * from usuario");
                while (rs.next()) {
                    System.out.println(rs.getString("nombre"));
                    System.out.println(rs.getString("documento"));
                    System.out.println(" ");
                }
            }
*/
            String deleteQuery = "Delete from usuario where id = 11";
            int rowsDeleted = conn.createStatement().executeUpdate(deleteQuery);
            if (rowsDeleted > 0) {
                System.out.println(rowsDeleted + " rows deleted");
                ResultSet rs = conn.createStatement().executeQuery("select * from usuario");
                while (rs.next()) {
                    System.out.println(rs.getString("nombre"));
                    System.out.println(rs.getString("documento"));
                    System.out.println(" ");
                }
            }

        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}