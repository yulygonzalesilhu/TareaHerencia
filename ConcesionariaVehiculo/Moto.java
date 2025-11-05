package ConcesionariaVehiculo;
class Moto extends Vehiculo {
    private int cilindrada;
    private String tipo; // deportiva

    public Moto(String marca, String modelo, double precio, int cilindrada, String tipo) {
        super(marca, modelo, precio);
        this.cilindrada = cilindrada;
        this.tipo = tipo;
    }

    public void acelerar() {
        System.out.println("La moto " + marca + " " + modelo + " acelera a gran velocidad (" + cilindrada + "cc).");
    }

    public void mostrarTipo() {
        System.out.println("Tipo de moto: " + tipo);
    }
}
