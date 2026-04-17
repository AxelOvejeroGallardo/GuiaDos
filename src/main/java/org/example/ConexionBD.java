package org.example;

import java.sql.*;

public class ConexionBD {
    private static final String URL = "jdbc:mysql://localhost:3306/alumnos";
    private static final String USER = "root";
    private static final String PASSWORD = "46557186Aa@";

    private static ConexionBD instancia;
    private Connection conexion;

    private ConexionBD(){
        try{
            conexion = DriverManager.getConnection(URL,USER,PASSWORD);
            System.out.println("Conexion exitosa a la base de datos");
        }catch (SQLException e){
            e.printStackTrace();
            throw new RuntimeException("Error al conectar a la base de datos");
        }
    }

    // Método público para obtener la instancia única
    public static ConexionBD getInstance(){
        if(instancia == null){
            instancia = new ConexionBD();
        }
        return instancia;
    }
    // Método para obtener la conexión
    public Connection getConexion(){
        return conexion;
    }
    // Método para cerrar la conexión
    public void cerrarConexion(){
        if(conexion != null){
            try{
                conexion.close();
                System.out.println("Conexion cerrada");
            }catch (SQLException e){
                e.printStackTrace();
            }
        }
    }


}
