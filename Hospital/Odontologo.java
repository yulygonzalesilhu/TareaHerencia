package Hospital;

public class Odontologo extends Trabajador {

    private String fechaNacimiento;

    public Odontologo(String nombre, String dni, String correo, String cargo, String sueldo, String fechaNacimiento) {
        super(nombre, dni, correo, cargo, sueldo);
        this.fechaNacimiento = fechaNacimiento;
    }


    public void mostrarFechaNac(){
        System.out.println(" la fecha de nacimiento del Odontologo es :"+fechaNacimiento );
    }
}


