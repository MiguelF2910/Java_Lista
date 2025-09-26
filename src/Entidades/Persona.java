package Entidades;

public class Persona {
    public String cedula;
    public String nombre;
    public String apellido;
    public char sexo;
    public int edad;

    public Persona()
    {
     this.cedula ="";
     this.nombre = "";
     this.apellido = "";
     this.sexo=' ';
     this.edad = 0;
    }
    public Persona(String cedula, String nombre, String apellido, char sexo , int edad)
    {
        this.cedula = cedula ;
        this.nombre = nombre;
        this.apellido =  apellido;
        this.sexo = sexo;
        this.edad = edad ;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "Persona{" +
                "cedula='" + cedula + '\'' +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", sexo=" + sexo +
                ", edad=" + edad +
                '}';
    }
}
