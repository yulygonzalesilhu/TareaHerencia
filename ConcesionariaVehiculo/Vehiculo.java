package ConcesionariaVehiculo;

public class Vehiculo {
    // atributo padre

        protected String marca;
        protected String modelo;
        protected double precio;

        protected static int contadorVehiculos = 0;

        public Vehiculo(String marca, String modelo, double precio) {
            this.marca = marca;
            this.modelo = modelo;
            this.precio = precio;
            contadorVehiculos++;
        }

        public void mostrarInfo() {
            System.out.println("Vehículo: " + marca + " " + modelo + " - Precio: S/ " + precio);
        }

        public void arrancar() {
            System.out.println("El vehículo " + marca + " " + modelo + " está arrancando...");
        }
    }




