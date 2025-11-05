package Hospital;

public class Doctor extends Trabajador {

    private  String horarioTrabajo;
    private String gradoProfesion;

    public Doctor(String nombre, String dni, String correo, String cargo, String sueldo, String horarioTrabajo, String gradoProfesion) {
        super(nombre, dni, correo, cargo, sueldo);
        this.horarioTrabajo = horarioTrabajo;
        this.gradoProfesion = gradoProfesion;

    }

    public void mostrarGrado(){
        System.out.println("el grado del Doctor es:"+gradoProfesion);
    }
    public void mostrarHorario(){
        System.out.println(" El horario de trabajo del Doctor es "+horarioTrabajo);
    }
}
