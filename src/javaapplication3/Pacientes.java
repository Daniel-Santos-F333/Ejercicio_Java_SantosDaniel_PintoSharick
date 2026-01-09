
package javaapplication3;

public class Pacientes {

    String nombre;
    String cedula;
    int edad;
    String motivo;
    int telefono;
    String tipo_Paciente;
    String estado;
    String rango_Edad;

    public String Rango_Edad(int edad) {
        return edad >= 18 ? "Mayor de edad" : "Menor de edad";
    }
    
    public Pacientes(String nombre, String cedula, int edad, String motivo, int telefono, String tipo_Paciente, String estado) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.edad = edad;
        this.motivo = motivo;
        this.telefono = telefono;
        this.tipo_Paciente = tipo_Paciente;
        this.estado = estado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public String getTipo_Paciente() {
        return tipo_Paciente;
    }

    public void setTipo_Paciente(String tipo_Paciente) {
        this.tipo_Paciente = tipo_Paciente;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
}

