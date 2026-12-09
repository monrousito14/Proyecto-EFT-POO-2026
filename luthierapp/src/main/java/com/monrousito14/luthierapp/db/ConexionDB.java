package com.monrousito14.luthierapp.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import java.io.InputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class ConexionDB {
    
    private static Properties cargarConfiguracion(){

        Properties propiedad = new Properties();

        Path archivo = Path.of(
            "config",
            "conexion.properties"
        );

        try (InputStream input = Files.newInputStream(archivo)) {
            
            propiedad.load(input);
        }
        catch (IOException e) {
            throw new IllegalArgumentException("No se pudo cargar conexion.properties" + e.getMessage());
        }

        return propiedad;
    }

    public Connection obtenerConexion() throws SQLException {

        Properties propiedad = cargarConfiguracion();

        String url = propiedad.getProperty("db.url");
        String user = propiedad.getProperty("db.user");
        String password = propiedad.getProperty("db.password");

        if (url == null || user == null || password == null) {
            throw new IllegalArgumentException("Faltan propiedades de conexion en el archivo");
        }

        return DriverManager.getConnection(url, user, password);
    }
}
