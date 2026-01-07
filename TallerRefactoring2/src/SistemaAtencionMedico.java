import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;

public class SistemaAtencionMedico {
    private static final int SENIOR_AGE = 65;
    private static final double SENIOR_DISCOUNT_RATE = 0.25;
    private static final double NO_DISCOUNT = 0.0;

    private List<Paciente> pacientes;
    private List<Medico> medicos;
    private List<ServicioMedico> serviciosMedicos;

    public SistemaAtencionMedico() {
        this.pacientes = new ArrayList<>();
        this.medicos = new ArrayList<>();
        this.serviciosMedicos = new ArrayList<>();
    }

    public List<Paciente> getPacientes() {
        return Collections.unmodifiableList(pacientes);
    }

    public List<Medico> getMedicos() {
        return Collections.unmodifiableList(medicos);
    }

    public List<ServicioMedico> getServiciosMedicos() {
        return Collections.unmodifiableList(serviciosMedicos);
    }

    public void agregarPaciente(Paciente paciente) {
        pacientes.add(paciente);
    }

    public void agregarMedico(Medico medico) {
        medicos.add(medico);
    }

    public void agregarServicioMedico(ServicioMedico servicioMedico) {
        serviciosMedicos.add(servicioMedico);
    }

    public void agendarConsulta(Paciente paciente, Consulta consulta) {
        double costoBase = consulta.getServicioMedico().getCosto();
        int edadPaciente = paciente.getEdad();

        double costoFinal = calcularValorFinalConsulta(costoBase, edadPaciente);
        System.out.println("Se han cobrado " + costoFinal + " dolares de su tarjeta de credito");

        // Encapsulate Collection: no se modifica la lista desde afuera
        paciente.getHistorialMedico().agregarConsulta(consulta);
    }

    // Rename Method (opcional): nombre mas descriptivo
    public double calcularValorFinalConsulta(double costoConsulta, int edadPaciente) {
        double descuento = calcularDescuentoPorEdad(costoConsulta, edadPaciente);
        return costoConsulta - descuento;
    }

    private double calcularDescuentoPorEdad(double costoConsulta, int edadPaciente) {
        if (edadPaciente >= SENIOR_AGE) {
            return costoConsulta * SENIOR_DISCOUNT_RATE;
        }
        return NO_DISCOUNT;
    }

    // Parameterize Method: una sola busqueda por nombre para evitar duplicacion
    public Paciente obtenerPaciente(String nombrePaciente) {
        return buscarPorNombre(pacientes, Paciente::getNombre, nombrePaciente);
    }

    public ServicioMedico obtenerServicioMedico(String nombreServicio) {
        return buscarPorNombre(serviciosMedicos, ServicioMedico::getNombre, nombreServicio);
    }

    public Medico obtenerMedico(String nombreMedico) {
        return buscarPorNombre(medicos, Medico::getNombre, nombreMedico);
    }

    private <T> T buscarPorNombre(List<T> lista, Function<T, String> obtenerNombre, String nombre) {
        for (T item : lista) {
            if (obtenerNombre.apply(item).equals(nombre)) {
                return item;
            }
        }
        return null;
    }
}
