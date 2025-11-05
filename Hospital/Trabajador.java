package Hospital;

public class Trabajador {

    /// atributos
    private String nombre;
    private String dni;
    private String correo;
    private String cargo;
    private String sueldo;

    public static int contarTrabajadoes= 0;

    public Trabajador(String nombre, String dni, String correo, String cargo, String sueldo) {
        this.nombre = nombre;
        this.dni = dni;
        this.correo = correo;
        this.cargo = cargo;
        this.sueldo = sueldo;
        contarTrabajadoes++;
    }
    public static int  obtenerTotalTrabajadores(){
        return contarTrabajadoes;
    }
     public  void mostrarInfo(){
         System.out.println("El nombre del trabajador es "+ nombre+"Su DNI es : "+ dni+" su correo es :"+correo);
         System.out.println("El cargo de trabajador es : "+ nombre+" y sueldo es :"+ sueldo);

     }
     public void trabajar(){
         System.out.println( nombre+ " esta laborando");
     }
     public void mostrarCorreo(){
         System.out.println(" su correo de "+ nombre);
     }

    @Override
    public String toString() {
        return "Trabajadores{" +
                "nombre='" + nombre + '\'' +
                ", dni='" + dni + '\'' +
                ", correo='" + correo + '\'' +
                ", cargo='" + cargo + '\'' +
                ", sueldo=" + sueldo +
                '}';
    }
}


