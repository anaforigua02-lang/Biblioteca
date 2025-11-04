package sistemabiblioteca;

import java.util.LinkedList;

public class Usuario {

    private String Nombre;
    private int ID;
    private LinkedList<Libro> ListaLibros;

    public Usuario(String Nombre, int ID) {
        this.Nombre = Nombre;
        this.ID = ID;
        this.ListaLibros = new LinkedList();
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public LinkedList<Libro> getListaLibros() {
        return ListaLibros;
    }

    public void setListaLibros(LinkedList<Libro> ListaLibros) {
        this.ListaLibros = ListaLibros;
    }

   

}
