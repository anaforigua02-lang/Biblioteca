package sistemabiblioteca;

import java.util.Scanner;

public class SistemaBiblioteca {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        do {
            System.out.println("===== SISTEMA DE BIBLIOTECA =====");
            System.out.println("1. Buscar libro");
            System.out.println("2. Alquilar libro");
            System.out.println("3. Inventariar libro");
            System.out.println("4. Mostrar todos los libros");
            System.out.println("5. Devolver libro");
            System.out.println("6. Salir");
            System.out.print("Elige una opcion: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: Debes ingresar un numero.\n");
                continue;
            }

            switch (opcion) {
                case 1: biblioteca.buscarLibro(); break;
                case 2: biblioteca.prestarLibro(); break;
                case 3: biblioteca.inventariarLibro(); break;
                case 4: biblioteca.mostrarLibros(); break;
                case 5: biblioteca.devolverLibro(); break;
                case 6:
                    System.out.println("Saliendo del sistema...");
                    sc.close();
                    return;
                default:
                    System.out.println("Opcion invalida.\n");
            }

            System.out.println("Presiona Enter para volver al menu principal...");
            sc.nextLine();

        } while (opcion != 6);
    }
}
