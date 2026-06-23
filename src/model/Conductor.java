package model;

public class Conductor {
    private String nombre;
    private String rut;
    private int horasTrabajo;

    public Conductor() {
    }

    public Conductor(String nombre, String rut, int horasTrabajo) {
        this.nombre = nombre;
        this.rut = rut;
        this.horasTrabajo = horasTrabajo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public int getHorasTrabajo() {
        return horasTrabajo;
    }

    public void setHorasTrabajo(int horasTrabajo) {
        this.horasTrabajo = horasTrabajo;
    }

    @Override
    public String toString() {
        return "nombre conductor: '" + nombre + "', rut: '" + rut  + "', horasTrabajo: " + horasTrabajo;
    }
}
