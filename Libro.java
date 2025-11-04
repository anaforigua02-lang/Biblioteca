package sistemabiblioteca;

public class Libro {

    private String Titulo;
    private String Autor;
    private String ISBN;
    private String Estado;

    public Libro(String Titulo, String Autor, String ISBN, String Estado) {
        this.Titulo = Titulo;
        this.Autor = Autor;
        this.ISBN = ISBN;
        this.Estado = Estado;
    }

    public String getTitulo() {
        return Titulo;
    }

    public void setTitulo(String Titulo) {
        this.Titulo = Titulo;
    }

    public String getAutor() {
        return Autor;
    }

    public void setAutor(String Autor) {
        this.Autor = Autor;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public String getEstado() {
        return Estado;
    }

    public void setEstado(String Estado) {
        if (Estado.equals("Prestado")) {
            this.Estado = Estado;
        } else {
            System.out.println("El libro esta Disponible");
        }

    }

   public void Devolver() {
        if (Estado.equals("Prestado")) {
            this.Estado = "dispoible";
        } 

    }
    @Override
    public String toString() {
        System.out.println("El titulo del libro es: " + Titulo);
        System.out.println("El autor del libro es: " + Autor);
        System.out.println("El codigo ISBN es: " + ISBN);
        System.out.println("El Estado del libro es: " + Estado);
        return null;
    

}
}