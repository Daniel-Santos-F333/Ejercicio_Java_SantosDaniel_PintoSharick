
package javaapplication3;

import java.util.Scanner;


public class MenuP {
    
   static int validacion(int valorMinimo, int valorMaximo, String mensaje) {
       boolean validar = false;
       int op = 0;
       do {
           try{
               System.out.println(mensaje);
               op = new Scanner(System.in).nextInt();
               while (op < valorMinimo || op > valorMaximo) {
                   System.out.println("Opción no válida, intente nuevamente.");
                   op = new Scanner(System.in).nextInt();
               }
                validar = true;
           }
           catch(Exception e){
               System.out.println("Error, solo se admiten números");
           }
       }
       while (validar == false);
       return op;
   }
   static String solicitarDatos(){
       String datos = "";
       int op = 0;
       do{
           try{
               System.out.println("Ingrese el motivo de consulta");
               int aux_datos = new Scanner(System.in).nextInt();
               if (aux_datos < 0) {
                   System.out.println("Error solo se permite una descripción");
               }else{
                   datos += aux_datos + ",";
                   op = validacion(1,2,"¿Desea continuar? \n1=Si\n2=No");
               }
            } catch( Exception e){
                System.out.println("Error, solo se admiten numeros enteros");
            }
       } while (op != 2);
       return datos.substring(0, datos.length() - 1);
   }
   
   static void mostrarDetalles(Pacientes p){
       if (p != null){
           
       
       System.out.println("*************************");
       System.out.println("Detalles del Paciente");
       System.out.println("*************************");
       System.out.println("Nombre "+p.getNombre());
       System.out.println("Cedula "+p.getCedula());
       System.out.println("Edad "+p.getEdad());
       System.out.println("Telefono "+p.getTelefono());
       System.out.println("Estado "+p.getEstado());
       System.out.println("Motivo "+p.getMotivo());
       }else {
           System.out.println("************************");
           System.out.println("Detalle del Paciente");
           System.out.println("************************");
           System.out.println("Este paciente ya se curó");
       }
   }
    public static void main(String[] args) {
        Pacientes p1 = null;
        Pacientes p2 = null;
        Pacientes p3 = null;
        Pacientes p4 = null;
        int opp = 0;
        do{
            System.out.println("""
                               1. REGISTRAR
                               2. VER PACIENTES
                               3. ELIMINAR
                               4. SALIR                                
                               """);
            opp = new Scanner(System.in).nextInt();
            switch (opp) {
                case 1:
                    System.out.println("Ingresa la cedula del paciente: ");
                    String cedula = new Scanner(System.in).nextLine();
                    System.out.println("Ingresa el nombre completo del paciente: ");
                    String nombre = new Scanner(System.in).nextLine();
                    int edad = validacion(1, 150, "Ingresa la edad del paciente: ");
                    System.out.println("Ingresa el telefono: ");
                    String telefono = new Scanner(System.in).nextLine();
                    System.out.println("Ingresa el motivo de la consulta: ");
                    String motivo = new Scanner(System.in).nextLine();
                    String datos = solicitarDatos();
                    if(p1 ==null){
                        p1 = new Pacientes(nombre, cedula, edad, motivo, telefono);
                    }
            }
        }
        
    }
}
