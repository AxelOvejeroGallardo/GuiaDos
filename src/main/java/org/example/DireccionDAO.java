package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DireccionDAO {

    public List<Direccion> obtenerDirecciones(){
        List<Direccion> lista = new ArrayList<>();

        Connection conexion = ConexionBD.getInstance().getConexion();

        try{
            String sql = "SELECT id, calle, altura, idAlumno FROM direcciones";

            PreparedStatement stmt = conexion.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                Direccion d = new Direccion(
                        rs.getInt("id"),
                        rs.getString("calle"),
                        rs.getInt("altura"),
                        rs.getInt("alumno_id")
                );
                lista.add(d);

            }
            rs.close();
            stmt.close();
        }catch (SQLException e){
            e.printStackTrace();
        }
        return lista;
    }

    public Direccion insertarDireccion(Direccion direccion){
        Connection conexion = ConexionBD.getInstance().getConexion();

        try {
            String sql = "INSERT INTO direcciones(calle, altura, alumno_id) VALUES(?,?,?)";
            PreparedStatement stmt = conexion.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);

            stmt.setString(1,direccion.getCalle());
            stmt.setInt(2,direccion.getAltura());
            stmt.setInt(3,direccion.getIdAlumno());

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if(rs.next()){
                int idGenerado = rs.getInt(1);
                direccion.setId(idGenerado);
            }
            rs.close();
            stmt.close();
        }catch (SQLException e){
            e.printStackTrace();
        }
        return direccion;
    }

    public boolean actualizarDireccion(Direccion direccion){
        Connection conexion = ConexionBD.getInstance().getConexion();

        try{
            String sql = "UPDATE direcciones SET calle=?, altura=?, alumno_id=? WHERE id=?";
            PreparedStatement stmt = conexion.prepareStatement(sql);

            stmt.setString(1,direccion.getCalle());
            stmt.setInt(1,direccion.getAltura());
            stmt.setInt(3,direccion.getIdAlumno());

            int filasAfectadas = stmt.executeUpdate();

            return  filasAfectadas > 0;

        }catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    public boolean checkIdAlumno(int id){
        Connection conexion = ConexionBD.getInstance().getConexion();
        try{
            String sql = "SELECT id FROM alumnos WHERE id=?";
            PreparedStatement stmt = conexion.prepareStatement(sql);
            stmt.setInt(1,id);
            ResultSet rs = stmt.executeQuery();

            return rs.next();

        }catch (SQLException e){
            e.printStackTrace();
            return false;
        }

    }

    public boolean eliminarDireccion(int id){
        Connection conexion = ConexionBD.getInstance().getConexion();

        try{
            String sql = "DELETE FROM direcciones WHERE id = ?";
            PreparedStatement stmt = conexion.prepareStatement(sql);

            stmt.setInt(1, id);

            int filas = stmt.executeUpdate();

            return filas > 0;

        }catch(SQLException e){
            e.printStackTrace();
            return false;
        }
    }
}
