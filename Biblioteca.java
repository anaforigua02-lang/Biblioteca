package sistemabiblioteca;

import java.util.LinkedList;
import java.util.Scanner;

public class Biblioteca {

    private LinkedList<Libro> libros;
    private LinkedList<Usuario> usuarios;
    private LinkedList<Prestamo> prestamos;
    private Scanner sc = new Scanner(System.in);

    public Biblioteca() {
        libros = new LinkedList<>();
        usuarios = new LinkedList<>();
        prestamos = new LinkedList<>();

        // Base inicial de libros
        libros.add(new Libro("Cien anos de soledad", "Gabriel Garcia Marquez", "12345", "Disponible"));
        libros.add(new Libro("El amor en los tiempos del colera", "Gabriel Garcia Marquez", "23456", "Disponible"));
        libros.add(new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", "34567", "Disponible"));
    }

    // --- BUSCAR LIBRO ---
    public void buscarLibro() {
        while (true) {
            System.out.println("=== BUSCAR LIBRO ===");
            System.out.println("1. Por titulo");
            System.out.println("2. Por autor");
            System.out.println("3. Por ISBN");
            System.out.println("0. Volver al menu principal");
            System.out.print("Elige una opcion: ");

            int opcion;
            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Debes ingresar un numero.\n");
                continue;
            }

            if (opcion == 0) {
                return;
            }

            System.out.print("Ingresa el dato de busqueda: ");
            String dato = sc.nextLine();

            boolean encontrado = false;
            for (Libro libro : libros) {
                switch (opcion) {
                    case 1:
                        encontrado = libro.getTitulo().equalsIgnoreCase(dato);
                        break;
                    case 2:
                        encontrado = libro.getAutor().equalsIgnoreCase(dato);
                        break;
                    case 3:
                        encontrado = libro.getISBN().equalsIgnoreCase(dato);
                        break;
                    default:
                        System.out.println("Opcion invalida.\n");
                        continue;
                }

                if (encontrado) {
                    libro.toString();
                    System.out.println();
                    return;
                }
            }
            System.out.println("No se encontro ningun libro con ese dato.\n");
        }
    }

    // --- ALQUILAR LIBRO ---
    // --- ALQUILAR LIBRO ---
    public void prestarLibro() {
        System.out.println("=== ALQUILAR LIBRO ===");

        Usuario usuario = null;

        // 1️⃣ Confirmar si el usuario esta registrado o registrar uno nuevo
        while (usuario == null) {
            System.out.print("Esta registrado en el sistema? (s/n): ");
            String respuesta = sc.nextLine();

            if (respuesta.equalsIgnoreCase("s")) {
                // Pedir C.C. hasta que se ingrese una valida y exista
                while (usuario == null) {
                    try {
                        System.out.print("Ingresa tu C.C.: ");
                        int cc = Integer.parseInt(sc.nextLine());
                        usuario = buscarUsuarioPorCC(cc);

                        if (usuario == null) {
                            System.out.println("No se encontro un usuario con esa C.C. Intenta de nuevo.\n");
                        } else {
                            System.out.println("Usuario encontrado: " + usuario.getNombre() + "\n");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Debe ingresar solo numeros.\n");
                    }
                }
            } else if (respuesta.equalsIgnoreCase("n")) {
                // Registrar nuevo usuario
                System.out.println("=== Registro de nuevo usuario ===");
                System.out.print("Nombre completo: ");
                String nombre = sc.nextLine();

                int cc = -1;
                boolean cedulaValida = false;

                // Validar C.C. hasta que sea correcta
                while (!cedulaValida) {
                    try {
                        System.out.print("C.C.: ");
                        cc = Integer.parseInt(sc.nextLine());
                        cedulaValida = true;
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Debe ingresar solo numeros.\n");
                    }
                }

                usuario = new Usuario(nombre, cc);
                usuarios.add(usuario);
                System.out.println("Usuario registrado exitosamente.\n");
            } else {
                System.out.println("Opcion invalida. Escribe 's' o 'n'.\n");
            }
        }

        // 2️⃣ Buscar libro con reintento automatico
        Libro libroEncontrado = null;
        while (libroEncontrado == null) {
            System.out.print("Titulo del libro a alquilar: ");
            String titulo = sc.nextLine();

            for (Libro libro : libros) {
                if (libro.getTitulo().equalsIgnoreCase(titulo)) {
                    libroEncontrado = libro;
                    break;
                }
            }

            if (libroEncontrado == null) {
                System.out.println("No se encontro un libro con ese titulo. Intenta de nuevo.\n");
            }
        }

        // 3️⃣ Verificar disponibilidad
        if (libroEncontrado.getEstado().equalsIgnoreCase("Prestado")) {
            System.out.println("El libro no esta disponible.\n");
            return;
        }

        // 4️⃣ Registrar el prestamo
        libroEncontrado.setEstado("Prestado");
        usuario.getListaLibros().add(libroEncontrado);
        prestamos.add(new Prestamo(libroEncontrado, usuario, null, null)); // fechas vacias

        System.out.println("Libro alquilado correctamente a " + usuario.getNombre() + ".\n");
    }

    // --- DEVOLVER LIBRO ---
    public void devolverLibro() {
        System.out.println("=== DEVOLVER LIBRO ===");

        Usuario usuario = null;

        // 1️⃣ Pedir C.C. hasta que se ingrese una valida
        while (usuario == null) {
            try {
                System.out.print("Ingresa tu C.C.: ");
                int cc = Integer.parseInt(sc.nextLine());
                usuario = buscarUsuarioPorCC(cc);

                if (usuario == null) {
                    System.out.println("No se encontro un usuario con esa C.C. Intenta de nuevo.\n");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Debes ingresar solo numeros en la C.C.\n");
            }
        }

        // 2️⃣ Verificar si tiene libros prestados
        if (usuario.getListaLibros().isEmpty()) {
            System.out.println("Este usuario no tiene libros prestados actualmente.\n");
            return;
        }

        // 3️⃣ Mostrar libros prestados
        System.out.println("Libros prestados por " + usuario.getNombre() + ":");
        for (Libro libro : usuario.getListaLibros()) {
            System.out.println("- " + libro.getTitulo());
        }

        // 4️⃣ Pedir titulo hasta que se encuentre un libro valido
        Libro libroADevolver = null;
        while (libroADevolver == null) {
            System.out.print("Escribe el titulo del libro que deseas devolver: ");
            String titulo = sc.nextLine();

            for (Libro libro : usuario.getListaLibros()) {
                if (libro.getTitulo().equalsIgnoreCase(titulo)) {
                    libroADevolver = libro;
                    break;
                }
            }

            if (libroADevolver == null) {
                System.out.println("No se encontro un libro con ese titulo. Intenta de nuevo.\n");
            }
        }

        // 5️⃣ Actualizar estado y eliminar de listas
        libroADevolver.setEstado("Disponible");
        usuario.getListaLibros().remove(libroADevolver);

        Prestamo prestamoAEliminar = null;
        for (Prestamo p : prestamos) {
            if (p.getLibroPrestado().equals(libroADevolver) && p.getUsuarioP().equals(usuario)) {
                prestamoAEliminar = p;
                break;
            }
        }
        if (prestamoAEliminar != null) {
            prestamos.remove(prestamoAEliminar);
        }

        System.out.println("Libro devuelto correctamente. Gracias!\n");
    }

    // --- INVENTARIAR LIBRO ---
    // --- INVENTARIAR LIBRO ---
    public void inventariarLibro() {
        System.out.println("=== INVENTARIAR LIBRO ===");

        System.out.print("Titulo: ");
        String titulo = sc.nextLine();
        System.out.print("Autor: ");
        String autor = sc.nextLine();
        System.out.print("ISBN: ");
        String isbn = sc.nextLine();

        libros.add(new Libro(titulo, autor, isbn, "Disponible"));
        System.out.println("Libro agregado correctamente.\n");

        // Pausa antes de volver al menu principal
        System.out.println("Presiona Enter para volver al menu principal...");
        sc.nextLine();
    }

    // --- MOSTRAR TODOS LOS LIBROS ---
    public void mostrarLibros() {
        System.out.println("=== LISTA DE LIBROS ===");
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.\n");
            return;
        }
        for (Libro libro : libros) {
            libro.toString();
            System.out.println("-------------------");
        }
    }

    // --- BUSCAR USUARIO POR CC ---
    private Usuario buscarUsuarioPorCC(int cc) {
        for (Usuario u : usuarios) {
            if (u.getID() == cc) {
                return u;
            }
        }
        return null;
    }
}
