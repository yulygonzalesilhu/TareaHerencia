package Biblioteca;

public class LibroEnLienea extends Libro{
    private  String formato;


    public LibroEnLienea(String titulo, int paginas, String autor, String añoPublicacion, int precio, String formato) {
        super(titulo, paginas, autor, añoPublicacion, precio);
        this.formato = formato;

    }
    public void verFormatoLibro(){
        System.out.println("El libro esta en formato "+formato);
    }
}
