package Hospital;

public class Enfermera extends Trabajador {

    private  String horarioTrabajo;
    private  int añosLabor;

    public Enfermera(String nombre, String dni, String correo, String cargo, String sueldo, String horarioTrabajo, int añosLabor) {
        super(nombre, dni, correo, cargo, sueldo);
        this.horarioTrabajo = horarioTrabajo;
        this.añosLabor = añosLabor;
    }

    public void mostrarAñolab(){;
        System.out.println("La Enfermera viene laborando:"+añosLabor +" Años");

    }
    public void mostrarHorario(){
        System.out.println(" El horario de trabajo del Doctor es "+horarioTrabajo);
    }
}
