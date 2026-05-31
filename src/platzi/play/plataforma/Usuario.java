package platzi.play.plataforma;
import platzi.play.contenido.Pelicula;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Usuario {
    public String nombre;
    public String email;
    public LocalDateTime fechaRegistro;
    public int numeroEntero;
    public long numeroGrande;
    public double numeroDecimal;

    public Usuario(String nombre, String email){
        this.nombre = nombre;
        this.email = email;
        this.fechaRegistro = LocalDateTime.now();
    }


    public void ver(Pelicula pelicula){
        System.out.println(nombre + " esta viendo: ");
        pelicula.reproducir();
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public int getNumeroEntero() {
        return numeroEntero;
    }

    public long getNumeroGrande() {
        return numeroGrande;
    }

    public double getNumeroDecimal() {
        return numeroDecimal;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}
