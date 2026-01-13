
package VISTA;


import CONTROLADOR.validacionp;
import static CONTROLADOR.validacionp.atenderP;
import static CONTROLADOR.validacionp.mostrarDetalles;

import MODELO.Pacientes;
import java.util.Scanner;


public class MENU {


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
            op = validacionp.validacion(1,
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
                    int edad = validacionp.validacion(1, 150, "Ingresa la edad del paciente: ");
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
