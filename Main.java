
// Clase Libro
class Libro {
    // Atributos (variables de instancia)
    private String titulo;
    private String autor;
    private int anioPublicacion;

    // Constructor
    public Libro(String titulo, String autor, int anioPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
    }

    // Método para mostrar información
    public void mostrarInformacion() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Año de publicación: " + anioPublicacion);
    }

    // Método para verificar si es un libro clásico
    public boolean esClasico() {
        return anioPublicacion < 1970;
    }
}


// Clase principal
public class Main {
    public static void main(String[] args) {
        
        // Instanciación de objetos
        Libro libro1 = new Libro("Cien Años de Soledad", "Gabriel García Márquez", 1967);
        Libro libro2 = new Libro("El código Da Vinci", "Dan Brown", 2003);

        // Uso de métodos
        libro1.mostrarInformacion();
        System.out.println("¿Es clásico? " + libro1.esClasico());
        System.out.println("-------------------------");

        libro2.mostrarInformacion();
        System.out.println("¿Es clásico? " + libro2.esClasico());
    }
}