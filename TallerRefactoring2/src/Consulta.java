import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Consulta {
    private static final boolean DEFAULT_REALIZADA = false;
    private static final DateTimeFormatter HORA_FORMAT = DateTimeFormatter.ofPattern("HH:mm");

    private LocalDateTime fechaHora;
    private Paciente paciente;
    private Medico medico;
    private ServicioMedico servicioMedico;
    private boolean realizada;
    private String diagnostico;
    private String tratamiento;
    private List<String> examenesMedicos;

    /**
     * Constructor principal: evita numeros magicos y usa LocalDateTime (pista del taller).
     */
    public Consulta(LocalDateTime fechaHora,
                    Paciente paciente,
                    Medico medico,
                    ServicioMedico servicioMedico,
                    String diagnostico,
                    String tratamiento,
                    List<String> examenesMedicos) {
        setFechaHora(fechaHora);
        setPaciente(paciente);
        setMedico(medico);
        setServicioMedico(servicioMedico);
        setDiagnostico(diagnostico);
        setTratamiento(tratamiento);
        setExamenesMedicos(examenesMedicos);
        this.realizada = DEFAULT_REALIZADA;
    }

    /**
     * Constructor de compatibilidad (mantiene la firma original). Internamente delega al constructor principal.
     */
    public Consulta(int dia,
                    int mes,
                    int anio,
                    String hora,
                    Paciente paciente,
                    Medico medico,
                    ServicioMedico servicioMedico,
                    String diagnostico,
                    String tratamiento,
                    List<String> examenesMedicos) {
        this(parseFechaHora(dia, mes, anio, hora), paciente, medico, servicioMedico, diagnostico, tratamiento, examenesMedicos);
    }

    private static LocalDateTime parseFechaHora(int dia, int mes, int anio, String hora) {
        LocalDate fecha = LocalDate.of(anio, mes, dia);
        LocalTime tiempo = LocalTime.parse(hora, HORA_FORMAT);
        return LocalDateTime.of(fecha, tiempo);
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        if (fechaHora == null) {
            throw new IllegalArgumentException("La fecha y hora no puede ser null");
        }
        this.fechaHora = fechaHora;
    }

    /**
     * Getter para conservar compatibilidad con codigo que esperaba una hora en String.
     */
    public String getHora() {
        return fechaHora.toLocalTime().format(HORA_FORMAT);
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public ServicioMedico getServicioMedico() {
        return servicioMedico;
    }

    public void setServicioMedico(ServicioMedico servicioMedico) {
        this.servicioMedico = servicioMedico;
    }

    public boolean isRealizada() {
        return realizada;
    }

    public void setRealizada(boolean realizada) {
        this.realizada = realizada;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }

    public List<String> getExamenesMedicos() {
        return Collections.unmodifiableList(examenesMedicos);
    }

    public void agregarExamen(String examen) {
        examenesMedicos.add(examen);
    }

    public void setExamenesMedicos(List<String> examenesMedicos) {
        if (examenesMedicos == null) {
            this.examenesMedicos = new ArrayList<>();
            return;
        }
        this.examenesMedicos = new ArrayList<>(examenesMedicos);
    }
}
