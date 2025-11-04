package sistemabiblioteca;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Prestamo {
    private Libro libroPrestado;
    private Usuario usuarioP;
    private LocalDateTime fechaPres;
    private LocalDateTime fechaDevo;

    public Prestamo(Libro libroPrestado, Usuario usuarioP, LocalDateTime fechaPres, LocalDateTime fechaDevo) {
        this.libroPrestado = libroPrestado;
        this.usuarioP = usuarioP;
        this.fechaPres = fechaPres;
        this.fechaDevo = fechaDevo;
    }

    // Getters y Setters
    public Libro getLibroPrestado() {
        return libroPrestado;
    }

    public void setLibroPrestado(Libro libroPrestado) {
        this.libroPrestado = libroPrestado;
    }

    public Usuario getUsuarioP() {
        return usuarioP;
    }

    public void setUsuarioP(Usuario usuarioP) {
        this.usuarioP = usuarioP;
    }

    public LocalDateTime getFechaPres() {
        return fechaPres;
    }

    public void setFechaPres(LocalDateTime fechaPres) {
        this.fechaPres = fechaPres;
    }

    public LocalDateTime getFechaDevo() {
        return fechaDevo;
    }

    public void setFechaDevo(LocalDateTime fechaDevo) {
        this.fechaDevo = fechaDevo;
    }

    // Metodo para mostrar informacion del prestamo
    public void info() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        System.out.println("=== INFORMACION DEL PRESTAMO ===");
        System.out.println("Libro prestado: " + libroPrestado.getTitulo());
        System.out.println("Usuario: " + usuarioP.getNombre());
        System.out.println("Fecha de prestamo: " + formato.format(fechaPres));
        System.out.println("Fecha de devolucion: " + formato.format(fechaDevo));
        System.out.println("==============================\n");
    }
}
