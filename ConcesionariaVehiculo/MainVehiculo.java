package ConcesionariaVehiculo;

public class MainVehiculo {
    public static void main(String[] args) {
        Vehiculo vehiculo1= new Vehiculo("toyota","234md",123.0000);
        Vehiculo vehiculo2= new Vehiculo("kawasky","234md",14.000);
        Vehiculo vehiculo3= new Vehiculo("hundai","sERmd",123.0000);

        vehiculo1.mostrarInfo();

        Carro carro1 =new Carro("ferrary","23CDS",12.333,4,"gas",true);
        Carro carro2 =new Carro("Lanboryini","23CDS",12.333,4,"gas",true);

        carro1.tocarClaxon();
        carro2.abrirMaletera();

        Combi combi1 = new Combi("volwagen","YAGS23",12.344,2,"pista");
        Combi combi2= new Combi("lifan","YAGS23",12.344,2,"pista");

        combi1.mostrarCapacidad();
        combi2.iniciarRuta();

        Moto moto1 = new Moto("Yamaha","N239",12.223,150,"deportivo");
        Moto moto2 = new Moto("Wansin","N239",18.223,250,"deportivo");

        moto1.acelerar();
        moto2.mostrarTipo();


        Bajaj bajaj1 = new Bajaj("tvs","discover",4.234,200,"M34");
        Bajaj bajaj2 = new Bajaj("bajaj","torito",5.234,200,"M34");

        bajaj1.mostrarDetalles();








    }
}
