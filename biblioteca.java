import java.time.LocalDate;
import java.util.ArrayList;

public class biblioteca {

    static ArrayList <Libro> libros = new ArrayList<>();

    // Consultar libros
    public static void consultarLibros() {

        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
            return;
        }

        for (Libro libro : libros) {
            libro.mostrarInfo();
        }
    }

    // Buscar libro
    public static Libro consultarLibro(int isbn) {

        for (Libro libro : libros) {

            if (libro.getIsbn() == isbn) {
                return libro;
            }
        }

        return null;
    }

    // Prestar libro
    public static void prestarLibro(int isbn) {

        Libro libro = consultarLibro(isbn);

        if (libro == null) {
            System.out.println("Libro no encontrado.");
            return;
        }

        if (libro.isDisponible()) {

            libro.cambiarDisponibilidad(false);
            System.out.println("Libro prestado correctamente.");

        } else {

            System.out.println("El libro ya está prestado.");
        }
    }

    // Devolver libro
    public static void devolverLibro(int isbn,
                                     LocalDate fechaLimite) {

        Libro libro = consultarLibro(isbn);

        if (libro == null) {
            System.out.println("Libro no encontrado.");
            return;
        }

        libro.cambiarDisponibilidad(true);

        LocalDate hoy = LocalDate.now();

        if (fechaLimite.isBefore(hoy)) {

            System.out.println("Entrega tardía.");
            System.out.println("Se aplica multa por retraso.");

        } else {

            System.out.println("Libro devuelto a tiempo.");
        }
    }

    // Verificar inventario
    public static void verificarInventario() {

        int disponibles = 0;
        int prestados = 0;

        for (Libro libro : libros) {

            if (libro.isDisponible()) {
                disponibles++;
            } else {
                prestados++;
            }
        }

        System.out.println("Libros disponibles: " + disponibles);
        System.out.println("Libros prestados: " + prestados);
    }
}