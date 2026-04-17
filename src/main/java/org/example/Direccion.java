package org.example;

public class Direccion {

    private int id;
    private String calle;
    private int altura;
    private int idAlumno;

    public Direccion(int id, String calle, int altura, int idAlumno) {
        this.id = id;
        this.calle = calle;
        this.altura = altura;
        this.idAlumno = idAlumno;
    }
    public Direccion(String calle, int altura, int idAlumno) {
        this.calle = calle;
        this.altura = altura;
        this.idAlumno = idAlumno;
    }

    public int getId() {
        return id;
    }

    public String getCalle() {
        return calle;
    }

    public int getAltura() {
        return altura;
    }

    public int getIdAlumno() {
        return idAlumno;
    }

    public void setId(int id) {
        this.id = id;
    }
}
