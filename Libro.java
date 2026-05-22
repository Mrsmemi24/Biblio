public class Libro {

    private int isbn;
    private String titulo;
    private boolean disponible;

    // Constructor
    public Libro(int isbn, String titulo) {

        this.isbn = isbn;
        this.titulo = titulo;
        this.disponible = true;
    }

    // Obtener ISBN
    public int getIsbn() {
        return isbn;
    }

    // Saber disponibilidad
    public boolean isDisponible() {
        return disponible;
    }

    // Cambiar disponibilidad
    public void cambiarDisponibilidad(boolean estado) {
        disponible = estado;
    }

    // Mostrar información
    public void mostrarInfo() {

        System.out.println("ISBN: " + isbn);
        System.out.println("Título: " + titulo);

        if (disponible) {
            System.out.println("Estado: Disponible");
        } else {
            System.out.println("Estado: Prestado");
        }

        System.out.println("----------------");
    }
}