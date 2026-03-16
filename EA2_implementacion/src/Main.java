import modelos.Biblioteca;
import modelos.Libro;
import modelos.Usuario;

public class Main {

    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        Libro libro1 = new Libro(1, "1984", "George Orwell", "Novela");
        Libro libro2 = new Libro(2, "El Hobbit", "Tolkien", "Fantasia");
        Libro libro3 = new Libro(3, "Cien años de soledad", "Gabriel García Márquez", "Novela");
        Libro libro4 = new Libro(4, "El coronel no tiene quien le escriba", "Gabriel García Márquez", "Novela");
        Libro libro5 = new Libro(5, "Patricia", "Albeiro Florez", "Novela");

        Usuario usuario1 = new Usuario("Samuel", "Caicedo", 10004521);
        Usuario usuario2 = new Usuario("Emma", "Moreno", 10002536);
        Usuario usuario3 = new Usuario("Ariana", "Ruiz", 10002589);

        biblioteca.agregarLibro(libro1);
        biblioteca.agregarLibro(libro2);
        biblioteca.agregarLibro(libro5);

        biblioteca.registrarUsuario(usuario1);
        biblioteca.registrarUsuario(usuario2);
        biblioteca.registrarUsuario(usuario3);

        Libro libroEncontradoPorTitle = biblioteca.buscarPorTitulo("1984");
        System.out.println(libroEncontradoPorTitle);

        Libro libroEncontradoPorAutor = biblioteca.buscarPorAutor("Tolkien");
        System.out.println(libroEncontradoPorAutor);

        biblioteca.prestarLibro(usuario2, libro5);
        biblioteca.prestarLibro(usuario2, libro1);
        biblioteca.prestarLibro(usuario1, libro1);
        biblioteca.prestarLibro(usuario2, libro2);
        biblioteca.prestarLibro(usuario2, libro3);

        biblioteca.devolverLibro(usuario1, libro2);
        biblioteca.devolverLibro(usuario2, libro2);
        biblioteca.devolverLibro(usuario2, libro2);
    }
}