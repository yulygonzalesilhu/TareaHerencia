package Biblioteca;

public class Libro {
    private String titulo;
    private int paginas;
    private String autor;
    private String añoPublicacion;
    private int precio;


    private static int contarLibros = 0;

    public Libro(String titulo, int paginas, String autor, String añoPublicacion, int precio) {
        this.titulo = titulo;
        this.paginas = paginas;
        this.autor = autor;
        this.añoPublicacion = añoPublicacion;
        this.precio = precio;


        contarLibros++;
    }


    public static int obtenerTotalLibros(){
        return contarLibros;
    }

    // metodos

    public void MostrarInfo (){
        System.out.println("El titulo del libro es "+ titulo);
        System.out.println("tiene "+ paginas+"paginas");
        System.out.println("El autor del libro es "+autor);
        System.out.println("Año de publicacion del libro es :"+añoPublicacion);
        System.out.println("El precio del Libro es :"+precio);

    }
    public void leerLibro(){
        System.out.println("leer el libro titulado "+titulo);

    }
    public  void contarPaginas(){
        System.out.println("contar paginas del libro "+titulo);
    }

    public void comprarLibro(){
         System.out.println(" comprar 2 libros de "+precio);
    }

    @Override
    public String toString() {
        return "Libro{" +
                "titulo='" + titulo + '\'' +
                ", paginas=" + paginas +
                ", autor='" + autor + '\'' +
                ", añoPublicacion='" + añoPublicacion + '\'' +
                ", precio=" + precio +
                '}';
    }
}
