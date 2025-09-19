
package tgarciaactividadpractica.Clases;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


public class Usuario {
    private String  nombreCompleto;
    private int edad;
    private String genero;
    private LocalDate fechaNacimiento;
    private String correo;
    private String id;
    
    public Usuario(String nombreCompleto, int edad, String genero,
            LocalDate fechaNacimiento, String correo, String id){
        this.nombreCompleto = nombreCompleto;
        this.edad = edad;
        this.genero = genero;
        this.fechaNacimiento = fechaNacimiento;
        this.correo = correo;
        this.id = id;
    }
    
    public String getNombreCompleto(){
        return nombreCompleto;
    }
    public void setNombreCompleto(String nombreCompleto){
        this.nombreCompleto = nombreCompleto;
    }
    public int getEdad(){
        return edad;
    }
    public void setEdad(int edad){
        this.edad = edad;
    }
    public String getGenero(){
        return genero;
    }
    public void setGenero(String genero){
        this.genero = genero;
    }
    public LocalDate getFechaNacimiento(){
        return fechaNacimiento;
    }
    public void setFechaNacimiento(LocalDate fechaNacimiento){
        this.fechaNacimiento = fechaNacimiento;
    }
    public String getCorreo(){
        return correo;
    }
    public void setCorreo(String correo){
        this.correo = correo;
    }
    public String getId(){
        return id;
    }
    public void setId(String id){
        this.id = id;
    }
    @Override
    public String toString() {
        return "Usuarios{" +
                "nombreCompleto='" + nombreCompleto + '\'' +
                ", edad=" + edad +
                ", genero='" + genero + '\'' +
                ", fechaNacimiento=" + fechaNacimiento +
                ", correo='" + correo + '\'' +
                ", id='" + id + '\'' +
                '}';
    }
     
}
