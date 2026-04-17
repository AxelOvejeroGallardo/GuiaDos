package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.SortedMap;

public class AlumnoDAO {
    public List<Alumno> obtenerAlumnos() {
        List<Alumno> lista = new ArrayList<>();
        Connection conexion =ConexionBD.getInstance().getConexion();

        try{
            String sql = "SELECT id, nombre, apellido, edad, email FROM alumnos";
            PreparedStatement stmt = conexion.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                Alumno a = new Alumno(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getInt("edad"),
                        rs.getString("email")
                );
                lista.add(a);
            }
            rs.close();
            stmt.close();
        }catch (SQLException e){
            e.printStackTrace();
        }
        return lista;
    }

    public Alumno insertarAlumno(Alumno alumno){
        Connection conexion = ConexionBD.getInstance().getConexion();
        try{
            String sql = "INSERT INTO alumnos(nombre,apellido,edad,email) VALUES(?,?,?,?)";
            PreparedStatement stmt = conexion.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

            stmt.setString(1, alumno.getNombre());
            stmt.setString(2, alumno.getApellido());
            stmt.setInt(3, alumno.getEdad());
            stmt.setString(4, alumno.getEmail());

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if(rs.next()){
                int idGenerado = rs.getInt(1);
                alumno.setId(idGenerado); // 🔥 le asignás el id al objeto
            }
            rs.close();
            stmt.close();
        }catch (SQLException e){
            e.printStackTrace();
        }
        return alumno;
    }

    public boolean actualizarAlumno(Alumno alumno){
        Connection conexion = ConexionBD.getInstance().getConexion();
        try{
            String sql = "UPDATE alumnos SET nombre=?, apellido=?, edad=?, email=? WHERE id=?";
            PreparedStatement stmt = conexion.prepareStatement(sql);

            stmt.setString(1,alumno.getNombre());
            stmt.setString(2,alumno.getApellido());
            stmt.setInt(3,alumno.getEdad());
            stmt.setString(4, alumno.getEmail());
            stmt.setInt(5,alumno.getId());

            int filasAfectadas = stmt.executeUpdate();

            return filasAfectadas > 0;

        }catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    public void direccionesAlumnos(){
        Connection conexion = ConexionBD.getInstance().getConexion();

        try{
            String sql = "SELECT a.id, a.nombre, a.apellido, a.edad, a.email, " +
                    "d.id AS direccion_id, d.calle, d.altura " +
                    "FROM alumnos a LEFT JOIN direcciones d ON a.id = d.alumno_id";

            PreparedStatement stmt = conexion.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                System.out.println(
                        "Alumno: " + rs.getInt("id") + " - " +
                                rs.getString("nombre") + " " +
                                rs.getString("apellido")
                );

                if(rs.getObject("direccion_id") != null){
                    System.out.println("Direccion: " +
                            rs.getString("Calle") +
                            rs.getInt("Altura")
                            );
                }else {
                    System.out.println(" Sin direccion");
                }
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void direccionAlumno(int id){
        Connection conexion = ConexionBD.getInstance().getConexion();

        try{
            String sql = "SELECT * FROM direcciones WHERE alumno_id=?";

            PreparedStatement stmt = conexion.prepareStatement(sql);
            stmt.setInt(1,id);

            ResultSet rs = stmt.executeQuery();

            boolean tieneDireccion = false;

            while(rs.next()){
                tieneDireccion = true;
                System.out.println(
                        rs.getInt("ID") + " - " +
                        rs.getString("Calle") + " - " +
                        rs.getInt("Altura") +
                        " (Almuno ID: " + rs.getInt("alumno_id")+ ")"
                );
            }
            if(!tieneDireccion){
                System.out.println("El alumno no tiene direcciones cargadas");
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public boolean eliminarAlumno(int id){
        Connection conexion = ConexionBD.getInstance().getConexion();

        try{
            String sql = "DELETE FROM alumnos WHERE id = ?";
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