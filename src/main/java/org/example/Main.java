package org.example;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        AlumnoDAO dao = new AlumnoDAO();
        DireccionDAO daoDireccion = new DireccionDAO();
        Scanner sk = new Scanner(System.in);

        String nombre;
        String apellido;
        int edad;
        String email;
        int id;

        int idDireccion;
        String calle;
        int altura;
        int idAlumno;

        int opcion = -1 ;

        while(opcion != 0){
            System.out.println("===== MENU =====");
            System.out.println("1 - Alta alumno");
            System.out.println("2 - Ver alumnos");
            System.out.println("3 - Actualizar datos de alumno");
            System.out.println("4 - Alta direccion");
            System.out.println("5 - Ver direcciones");
            System.out.println("6 - Actualizar direccion");
            System.out.println("7 - Ver todas las direcciones con sus alumnos");
            System.out.println("8 - Ver direcciones de un alumno especifico");
            System.out.println("9 - Eliminar alumno");
            System.out.println("10 - Eliminar direccion");
            System.out.println("0 - Salir");
            System.out.println("================");
            System.out.print("Seleccione una opcion: ");
            opcion = sk.nextInt();

            switch (opcion){
                case 1:{
                    System.out.println("Ingrese el nombre:");
                    nombre = sk.nextLine();

                    System.out.println("Ingrese el apellido:");
                    apellido = sk.nextLine();

                    System.out.println("Ingrese la edad:");
                    edad = sk.nextInt();
                    sk.nextLine();

                    System.out.println("Ingrese el email:");
                    email = sk.nextLine();

                    //SIN ID
                    Alumno alumnoX = new Alumno(nombre, apellido, edad, email);

                    // Insertar
                    alumnoX = dao.insertarAlumno(alumnoX);

                    System.out.println("Alumno creado con ID: " + alumnoX.getId());
                }
                break;
                case 2: {
                    // Mostrar todos
                    for (Alumno u : dao.obtenerAlumnos()) {
                        System.out.println(
                                u.getId() + " - " +
                                        u.getNombre() + " " +
                                        u.getApellido() + " - " +
                                        u.getEdad() + " - " +
                                        u.getEmail()
                        );
                    }
                }
                break;
                case 3:{
                    System.out.println("Actualizar alumno");

                    System.out.println("Ingrese el nombre:");
                    nombre = sk.nextLine();

                    System.out.println("Ingrese el apellido:");
                    apellido = sk.nextLine();

                    System.out.println("Ingrese la edad:");
                    edad = sk.nextInt();
                    sk.nextLine();

                    System.out.println("Ingrese el email:");
                    email = sk.nextLine();

                    System.out.println("Ingrese el id del alumno:");
                    id = sk.nextInt();

                    // 🔥 SIN ID
                    Alumno alumnoX = new Alumno(id,nombre, apellido, edad, email);

                    boolean checkAlumno = dao.actualizarAlumno(alumnoX);

                    if (checkAlumno == true){
                        System.out.println("Actualizacion exitosa");
                    }else {
                        System.out.println("Error en la actualizacion");
                    }
                }
                break;
                case 4:{
                    sk.nextLine();
                    System.out.println("Ingrese la calle:");
                    calle = sk.nextLine();

                    System.out.println("Ingrese la altura:");
                    altura =sk.nextInt();
                    sk.nextLine();

                    System.out.println("Ingrese el Id del alumno:");
                    idAlumno = sk.nextInt();

                    Direccion direccion = new Direccion(calle,altura,idAlumno);

                    if(daoDireccion.checkIdAlumno(direccion.getId())){
                        direccion = daoDireccion.insertarDireccion(direccion);

                        System.out.println("Direccion creada con ID: " + direccion.getId());
                    }else {
                        System.out.println("Error: el id del alumno no existe");
                    }

                }
                break;
                case 5:{
                    for(Direccion e : daoDireccion.obtenerDirecciones()){
                        System.out.println(
                                e.getId() + " - " +
                                        e.getCalle() + " - " +
                                        e.getAltura() + " - " +
                                        e.getIdAlumno()
                        );
                    }
                }
                break;
                case 6: {
                    System.out.println("Actualizar direccion");

                    System.out.println("Ingrese la calle:");
                    calle = sk.nextLine();

                    System.out.println("Ingrese la altura:");
                    altura = sk.nextInt();
                    sk.nextLine();

                    System.out.println("Ingrese el ID del alumno:");
                    idAlumno = sk.nextInt();

                    Direccion direccion = new Direccion(calle,altura,idAlumno);
                    if(daoDireccion.checkIdAlumno(direccion.getId())){
                        boolean checkDireccion = daoDireccion.actualizarDireccion(direccion);
                        if(checkDireccion == true){
                            System.out.println("Actualizacion exitosa");
                        }else {
                            System.out.println("Error al actualizar algun dato");
                        }
                    }else {
                        System.out.println("Error: el alumno no existe");
                    }
                }
                break;
                case 7:{
                    dao.direccionesAlumnos();
                }
                break;
                case 8:{
                    sk.nextLine();
                    System.out.println("Ingrese el id de un alumno:");
                    id = sk.nextInt();
                    if(daoDireccion.checkIdAlumno(id)){
                        dao.direccionAlumno(id);
                    }else {
                        System.out.println("Error: el id no existe");
                    }

                }
                break;
                case 9:{
                    sk.nextLine();
                    System.out.println("Ingrese el id del alumno para eliminar:");
                    id = sk.nextInt();

                    if(daoDireccion.checkIdAlumno(id)){
                        dao.eliminarAlumno(id);
                    }else {
                        System.out.println("ERROR: el id no existe");
                    }
                }
                break;
                case 10:{
                    sk.nextLine();
                    System.out.println("Ingrese el id de la direccion para eliminar:");
                    idDireccion = sk.nextInt();

                    if(daoDireccion.checkIdAlumno(idDireccion)){
                        daoDireccion.eliminarDireccion(idDireccion);
                    }else {
                        System.out.println("ERROR: el id no existe");
                    }
                }
                break;
                case 0: {
                    System.out.println("Adios...");
                }
                break;
                default:{
                    System.out.println("Opcion incorrecta");
                }
            }
        }

        ConexionBD.getInstance().cerrarConexion();

    }
}