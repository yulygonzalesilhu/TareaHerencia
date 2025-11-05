package ConcesionariaVehiculo;

class Combi extends Vehiculo {
    private int capacidadPasajeros;
    private String ruta;

    public Combi(String marca, String modelo, double precio, int capacidadPasajeros, String ruta) {
        super(marca, modelo, precio);
        this.capacidadPasajeros = capacidadPasajeros;
        this.ruta = ruta;
    }

    public void iniciarRuta() {
        System.out.println("La combi " + marca + " " + modelo + " inicia la ruta " + ruta + ".");
    }

    public void mostrarCapacidad() {
        System.out.println("Capacidad de pasajeros: " + capacidadPasajeros);
    }
}