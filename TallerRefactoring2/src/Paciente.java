public class Paciente extends Persona {
    private static final int SENIOR_AGE = 65;

    private final HistorialMedico historialMedico;
    public Paciente(String nombre, int edad, String genero, String direccion, String telefono, String correoElectronico) {
        super(nombre, edad, genero, direccion, telefono, correoElectronico);
        this.historialMedico = new HistorialMedico();
    }

    public HistorialMedico getHistorialMedico() {
        return historialMedico;
    }

    public boolean esAdultoMayor(){
        return super.getEdad() >= SENIOR_AGE;
    }
}