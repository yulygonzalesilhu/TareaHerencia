package Biblioteca;

public class MainLibro {
    public static void main(String[] args) {
        Libro libro1 = new Libro("Don Qijote", 200, "Miguel Cervantes", "2005", 45);
        Libro libro2 = new Libro("cien años de soledad", 120, "Grabiel Garcia Marques", "2005", 25);
        Libro libro3 = new Libro("el mundo es ancho y ajeno", 150, "ciro alegria", "1945", 35);

        libro1.MostrarInfo();


        LibroEnLienea libroEnLienea1 = new LibroEnLienea("Aves sin nido", 156, "Florinda", "1999", 45, "word");
        LibroEnLienea libroEnLienea2 = new LibroEnLienea("pulgarcito", 166, "pedro", "1956", 55, "word");
        LibroEnLienea libroEnLienea3 = new LibroEnLienea("Padre rico Padre pobre", 186, "Robert Kiyosaki", "2003", 35, "pdf");

        libroEnLienea1.verFormatoLibro();
        libroEnLienea2.comprarLibro();
        libroEnLienea3.MostrarInfo();
    }

}

