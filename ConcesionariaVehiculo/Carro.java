package ConcesionariaVehiculo;

public class Carro extends Vehiculo {
    // Atributos específicos
    private int numeroPuertas;
    private String tipoCombustible; // gasolina, diésel, eléctrico, etc.


    // Constructor


    public Carro(String marca, String modelo, double precio, int numeroPuertas, String tipoCombustible, boolean aireAcondicionado) {
        super(marca, modelo, precio);
        this.numeroPuertas = numeroPuertas;
        this.tipoCombustible = tipoCombustible;

    }

    //  Métodos propios del carro
    public void abrirMaletera() {
        System.out.println("La maletera del carro " + modelo + " está abierta.");
    }


    public void tocarClaxon() {
        System.out.println("tiii! El carro " + modelo + " está tocando el claxon ");
    }

    // Método para mostrar toda la información
    public void mostrarDetalles() {
        System.out.println("Información del Carro");
        System.out.println("Puertas: " + numeroPuertas);
        System.out.println("Combustible: " + tipoCombustible);

    }
}

