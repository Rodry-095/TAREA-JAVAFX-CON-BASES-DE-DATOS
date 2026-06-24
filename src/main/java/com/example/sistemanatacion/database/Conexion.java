package com.example.sistemanatacion.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    //punto 1. variable estática para guardar la única instancia (Singleton)
    private static Connection instance = null;

    //punto 2. datos de conexión (Asegúrate de que coincidan con tu base en Postgres)
    private static final String URL = "jdbc:postgresql://localhost:5432/sistemanatacion";
    private static final String USER = "postgres";
    private static final String PASSWORD = "09595a";

    //punto3. constructor privado (requisito del Singleton)
    private Conexion() {}

    //punto 4. método para obtener la instancia (con manejo de excepciones)
    public static Connection getInstance() {
        if (instance == null) {
            try {
                //aqui se registra el driver y se conecta
                instance = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("¡Conexión exitosa a la base de datos!");
            } catch (SQLException e) {
                System.err.println("Error al conectar a la base de datos: " + e.getMessage());
            }
        }
        return instance;
    }
}
