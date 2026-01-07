public class Medico extends Persona {

    private static final String DEFAULT_TREATMENT = "Conservador...";

    public Medico(String nombre, int edad, String genero, String direccion, String telefono, String correoElectronico) {
        super(nombre, edad, genero, direccion, telefono, correoElectronico);
    }

    /**
     * Rename Method: "realizaConsul" -> "realizarConsulta".
     * Remove Parameter: se eliminaron parametros que no se usaban.
     */
    public void realizarConsulta(Paciente paciente, SistemaAtencionMedico sistemaAtencionMedico) {
        System.out.println("Realizando consulta a " + paciente.getNombre());
        prescribirTratamiento(paciente, DEFAULT_TREATMENT);
    }

    /**
     * Hide Method: solo debe usarse dentro de Medico.
     */
    private void prescribirTratamiento(Paciente paciente, String tratamiento) {
        System.out.println("Prescribiendo tratamiento: " + tratamiento);
    }

    // Rename Method: "adminMedicamento" -> "administrarMedicamento"
    public void administrarMedicamento(Paciente paciente, String medicamento) {
        // Implementacion para administrar medicamentos al paciente.
    }
}
