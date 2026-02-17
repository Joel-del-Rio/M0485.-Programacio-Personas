/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package delRioDecabo.visita;

import delRioDecabo.model.Cliente;
import delRioDecabo.model.Empleado;
import delRioDecabo.model.Persona;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author joeli
 */
public class Practica_Personas {

    private static ArrayList<Persona> personas = new ArrayList<>();

    public static void main(String[] args) {

        int opc;
        do {
            opc = menu();
            switch (opc) {
                case 1:
                    darAlta();
                    break;
                case 2:
                    darBaja();
                    break;
                case 3:
                    modificar();
                    break;
                case 4:
                    mostrar();
                    break;
                case 5:
                    buscar();
                    break;
            }
        } while (opc != 6);
    }

    public static int menu() {
        Scanner sc = new Scanner(System.in);
        System.out.println("1) Dar de alta");
        System.out.println("2) Dar de baja");
        System.out.println("3) Modificar");
        System.out.println("4) Mostrar");
        System.out.println("5) Buscar");
        System.out.println("6) Salir");
        int opc = sc.nextInt();
        return opc;
    }

    public static boolean comprovePersona(int idPersona) {
        boolean comprove = true;
        for (Persona p : personas) {
            if (p.getIdPersona() == idPersona) {
                comprove = false;
            }
        }
        return comprove;
    }

    public static void darAlta() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Quieres dar de alta un empleado o un cliente?");
        String condition = sc.nextLine();

        System.out.println("Tienes vehiculo?");
        boolean vehiculo = sc.nextBoolean();

        System.out.println("Introduce el ID de la persona:");
        int idPersonas = sc.nextInt();

        if (comprovePersona(idPersonas) == true) {
            System.out.println("Introduce el nombre:");
            String a = sc.nextLine();
            String nombre = sc.nextLine();
            System.out.println("Introduce el genero (M/F):");
            char genero = sc.next().charAt(0);
            System.out.println("Introduce la edad:");
            int edad = sc.nextInt();
            System.out.println("Introduce la direccion:");
            String b = sc.nextLine();
            String direccion = sc.nextLine();

            if (condition.equalsIgnoreCase("empleado")) {

                System.out.println("Intdroduce el ID del empleado");
                int idEmpleado = sc.nextInt();

                System.out.println("Introduce el sueldo:");
                double sueldo = sc.nextInt();
                if (vehiculo == true) {
                    System.out.println("Introduce la matricula del vehiculo:");
                    String matricula = sc.nextLine();
                    Persona empleado = new Empleado(idEmpleado, sueldo, idPersonas, nombre, genero, edad, direccion);
                    empleado.addVehiculo(matricula);
                    personas.add(empleado);
                } else {
                    personas.add(new Empleado(idEmpleado, sueldo, idPersonas, nombre, genero, edad, direccion));
                }
            } else if (condition.equalsIgnoreCase("cliente")) {

                System.out.println("Introduce el id del cliente:");
                int idCliente = sc.nextInt();

                System.out.println("El Cliente ya esta dado de alta");

                System.out.println("Introduce la fecha de registro:");
                String fechaRegistro = sc.nextLine();
                System.out.println("El cliente es vip?");
                boolean vip = sc.nextBoolean();
                if (vehiculo == true) {
                    System.out.println("Introduce la matricula del vehiculo:");
                    String matricula = sc.nextLine();
                    Persona cliente = new Cliente(idCliente, fechaRegistro, vip, idPersonas, nombre, genero, edad, direccion);
                    cliente.addVehiculo(matricula);
                    personas.add(new Cliente(idCliente, fechaRegistro, vip, idPersonas, nombre, genero, edad, direccion));
                } else {
                    personas.add(new Cliente(idCliente, fechaRegistro, vip, idPersonas, nombre, genero, edad, direccion));
                }
            } else {
                System.out.println("Entidad no encontrada");
            }
        } else {
            System.out.println("La Persona ya esta dada de alta");
        }
    }

    public static void darBaja() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el ID de la persona que quieres dar de baja:");
        int idPersona = sc.nextInt();

        if (comprovePersona(idPersona) == false) {
            for (Persona p : personas) {
                if (p.getIdPersona() == idPersona);
                personas.remove(p);
            }
            System.out.println("Persona eliminada correctamente");
        } else {
            System.out.println("Esta persona no esta registrada");
        }
    }

    public static void modificar() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el ID de la persona que quieres modificar:");
        int idPersona = sc.nextInt();

        if (comprovePersona(idPersona) == false) {
            System.out.println("Nombre: ");
            String n = sc.nextLine();
            String nombre = sc.nextLine();
            System.out.println("Genero (M/F): ");
            char genero = sc.next().charAt(0);
            System.out.println("Edad: ");
            int edad = sc.nextInt();
            System.out.println("Direccion: ");
            String direccion = sc.nextLine();

            for (Persona persona : personas) {
                if (comprovePersona(idPersona) == false) {
                    persona.setNombre(nombre);
                    persona.setGenero(genero);
                    persona.setEdad(edad);
                    persona.setDireccion(direccion);
                    int index = personas.indexOf(persona);
                    personas.set(index, persona);
                    break;
                }
            }

            System.out.println("Persona modificada correctamente");
        } else {
            System.out.println("Esta persona no esta registrada");
        }
    }

    public static void mostrar() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el ID de la persona que quieres modificar:");
        int idPersona = sc.nextInt();
        if (comprovePersona(idPersona) == false) {
            for (Persona persona : personas) {
                if (comprovePersona(idPersona) == false) {
                    System.out.println("-----------------");
                    System.out.println("Nombre: " + persona.getNombre());
                    System.out.println("Genero: " + persona.getGenero());
                    System.out.println("Edad: " + persona.getEdad());
                    System.out.println("Direccion: " + persona.getDireccion());
                    System.out.println("-----------------");
                    break;
                }
            }
        } else {
            System.out.println("No existe el ID de la persona.");
        }
    }
    
    public static void buscar() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nombre de la persona que quieres buscar: ");
        String nombre = scanner.nextLine();
        boolean existe = false;

        for (Persona persona : personas) {
            if (persona.getNombre().equalsIgnoreCase(nombre)) {
                existe = true;
                System.out.println("-----------------");
                System.out.println("Nombre: " + nombre);
                System.out.println("Genero: " + persona.getGenero());
                System.out.println("Edad: " + persona.getEdad());
                System.out.println("Direccion: " + persona.getDireccion());
                System.out.println("-----------------");
                break;
            }
        }
        if (!existe) {
            System.out.println("No existe la persona.");
        }
    }
}
