/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package delRioDecabo.model;

/**
 *
 * @author joeli
 */
public abstract class Persona {

    protected int idPersona;
    protected String nombre;
    protected char genero;
    protected int edad;
    protected String direccion;
    private Vehiculo vehiculo;

    public Persona(int idPersona, String nombre, char genero, int edad, String direccion) {
        this.idPersona = idPersona;
        this.nombre = nombre;
        this.genero = genero;
        this.edad = edad;
        this.direccion = direccion;
    }
 
    public int getIdPersona() {
        return idPersona;
    }
    
    public void setIdPersona(int idPersonas) {
        this.idPersona = idPersona;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public char getGenero() {
        return genero;
    }

    public void setGenero(char genero) {
        this.genero = genero;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    
    public void addVehiculo(String matricula) {
        this.vehiculo = new Vehiculo(matricula);
    }
    
    
    
}
