package CONTROLADOR;

import MODELO.Pacientes;
import java.util.Scanner;

public class validacionp {

  public static int validacion(int valorMinimo, int valorMaximo, String mensaje) {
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

    public static void atenderP(Pacientes p) {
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

    public static void mostrarDetalles(Pacientes p) {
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
}
