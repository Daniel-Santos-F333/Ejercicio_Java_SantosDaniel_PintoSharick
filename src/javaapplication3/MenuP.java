package javaapplication3;

import java.util.Scanner;

public class MenuP {

    static int validacion(int valorMinimo, int valorMaximo, String mensaje) {
        boolean validar = false;
        int op = 0;
        do {
            try {
                System.out.println(mensaje);
                op = new Scanner(System.in).nextInt();
                while (op < valorMinimo || op > valorMaximo) {
                    System.out.println("Opción no válida, intente nuevamente.");
                    op = new Scanner(System.in).nextInt();
                }
                validar = true;
            } catch (Exception e) {
                System.out.println("Error, solo se admiten números");
            }
        } while (validar == false);
        return op;
    }

    static void atenderP(Pacientes p) {
        if (p != null && p.getEstado().equals("En espera")) {
            System.out.println("""
                              *******************************
                              ===============================
                              ===============================
                              """);
            System.out.println("Paciente" + p.getNombre());
            System.out.println("Estado de disponibilidad" + p.getEstado());
            int opp = validacion(1, 2, "Atender a este paciente? \n1=si \n2=no");
            if (opp == 1) {
                p.setEstado("Atendido");
                System.out.println("Fue actualizado correctamente");
            } else {
                System.out.println("El paciente sigue en espera");
            }
        }
    }

    static void mostrarDetalles(Pacientes p) {
        if (p != null) {

            System.out.println("=========================");
            System.out.println("*************************");
            System.out.println("Detalles del Paciente");
            System.out.println("*************************");
            System.out.println("==========================");
            System.out.println("Nombre " + p.getNombre());
            System.out.println("Cedula " + p.getCedula());
            System.out.println("Edad " + p.getEdad());
            System.out.println("Telefono " + p.getTelefono());
            System.out.println("Estado " + p.getEstado());
            System.out.println("Motivo " + p.getMotivo());
        } else {
            System.out.println("************************");
            System.out.println("Detalle del Paciente");
            System.out.println("************************");
            System.out.println("Este paciente esta en espera");
        }
    }

    public static void main(String[] args) {
        Pacientes p1 = null;
        Pacientes p2 = null;
        Pacientes p3 = null;
        Pacientes p4 = null;
        int op = 0;
        do {
            System.out.println("*************************");
            System.out.println("       OPCIONES");
            System.out.println("=========================");
            op = validacion(1,
                    4,
                    """
                       \n1 = Registrar paciente
                       \n2 = Mostrar pacientes
                       \n3 = Atender pacientes
                       \n4 = Salir
                       """);
            switch (op) {
                case 1:
                    System.out.println("Ingresa la cedula del paciente: ");
                    String cedula = new Scanner(System.in).nextLine();
                    System.out.println("Ingresa el nombre completo del paciente: ");
                    String nombre = new Scanner(System.in).nextLine();
                    int edad = validacion(1, 150, "Ingresa la edad del paciente: ");
                    System.out.println("Ingresa el telefono: ");
                    String telefono = new Scanner(System.in).nextLine();
                    System.out.println("Ingrese el motivo");
                    String motivo = new Scanner(System.in).nextLine();

                    if (p1 == null) {
                        p1 = new Pacientes(nombre, cedula, edad, motivo, telefono, "", "En espera");
                    } else {
                        if (p2 == null) {
                            p2 = new Pacientes(nombre, cedula, edad, motivo, telefono, "", "En espera");
                        } else {
                            if (p3 == null) {
                                p3 = new Pacientes(nombre, cedula, edad, motivo, telefono, "", "En espera");
                            } else {
                                if (p4 == null) {
                                    p4 = new Pacientes(nombre, cedula, edad, motivo, telefono, "", "En espera");
                                } else {
                                    System.out.println("No existen cupos");
                                }
                            }
                        }
                    }
                    break;
                case 2:
                    mostrarDetalles(p1);
                    mostrarDetalles(p2);
                    mostrarDetalles(p3);
                    mostrarDetalles(p4);
                    break;
                case 3:
                    atenderP(p1);
                    atenderP(p2);
                    atenderP(p3);
                    atenderP(p4);
                    break;
            }  
        }while (op != 4);
    }
}
