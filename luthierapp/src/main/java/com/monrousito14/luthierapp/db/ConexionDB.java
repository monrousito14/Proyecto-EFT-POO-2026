package com.monrousito14.luthierapp.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    
    private static final String URL = "jdbc:oracle:thin:@localhost:1521:FREEPDB"; //ORCL

    private static final String USER = "usuario_desarrollador";
    private static final String PASS = "123456";

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static void main(String[] args){
        try (Connection conn = obtenerConexion()){
            System.out.println("Conexion exitosa en la BD!");
        } catch (SQLException e) {
            System.out.println("Error al conectar la BD" + e.getMessage());
        }
    }
}
