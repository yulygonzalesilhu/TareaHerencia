package ConcesionariaVehiculo;

public class Bajaj extends Vehiculo {
    // Atributos específicos de la moto Bajaj
    private int cilindrada;
    private String tipo; // Ejemplo: "Deportiva", "Urbana", "Touring"

    // Constructor


    public Bajaj(String marca, String modelo, double precio, int cilindrada, String tipo) {
        super(marca, modelo, precio);
        this.cilindrada = cilindrada;
        this.tipo = tipo;
    }


    //metodo propio de baja
    public void mostrarDetalles() {
        System.out.println(" Información de la Moto Bajaj ");
        System.out.println("Cilindrada: " + cilindrada + " cc");
        System.out.println("Tipo: " + tipo);
    }

}

