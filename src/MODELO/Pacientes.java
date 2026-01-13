
package MODELO;

public class Pacientes {
    

    String nombre;
    String cedula;
    int edad;
    String motivo;
    String telefono;
    String tipo_Paciente;
    String estado;

    
    public Pacientes(String nombre, String cedula, int edad, String motivo, String telefono, String tipo_Paciente, String estado) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.edad = edad;
        this.motivo = motivo;
        this.telefono = telefono;
        this.tipo_Paciente = edad_paciente();
        this.estado = estado;
    }
    
    String edad_paciente(){
        if(edad <18){
            return tipo_Paciente = "menor";
        }else{
            return tipo_Paciente = "adulto";
        }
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

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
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
    

