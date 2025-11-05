package Hospital;

public class MainTrabajadores {
    public static void main(String[] args) {
        Trabajador trabajadores1 = new Trabajador("Mario", "745890", "marionsnm39@gmail,", "contador ", "$1.123");
        Trabajador trabajadores2 = new Trabajador("Mario", "745890", "marionsnm39@gmail,", "contador ", "$1.123");
        Trabajador trabajadores4 = new Trabajador("Mario", "745890", "marionsnm39@gmail,", "contador ", "$1.123");

        trabajadores1.trabajar();
        trabajadores1.mostrarInfo();



        System.out.println("total de trabajadores son:"+ Trabajador.obtenerTotalTrabajadores());

        Doctor doctor1 = new Doctor("maria", "6837943", "marindkq@", "Doctor", "$1.000", "8pm_5pm", "Doctorado");
        doctor1.mostrarGrado();
        doctor1.mostrarInfo();

        Enfermera enfermera1 = new Enfermera("luna", "6738743", "lumbdhsu@", "Enfermera", "$ 1.200", "6pm_7pm", 10);
        enfermera1.mostrarAñolab();
        enfermera1.mostrarCorreo();

        Odontologo odontologo1 = new Odontologo("yuri", "6734793", "yuybsgd@", "sacar dientes", "$1.233", "01/12/1999");
        odontologo1.mostrarFechaNac();
        odontologo1.mostrarInfo();
    }
}
