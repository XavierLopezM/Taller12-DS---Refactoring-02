import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public class Main {
    private static SistemaAtencionMedico sistemaAtencionMedica;

    // Replace Magic Number with Symbolic Constant
    private static final String PACIENTE_NOMBRE = "Dario";
    private static final int PACIENTE_EDAD = 21;
    private static final String PACIENTE_GENERO = "Masculino";
    private static final String PACIENTE_DIRECCION = "Floresta 2";
    private static final String PACIENTE_TELEFONO = "0948759754";
    private static final String PACIENTE_CORREO = "dlaborde@espol.edu.ec";

    private static final String MEDICO_NOMBRE = "Nohelia";
    private static final int MEDICO_EDAD = 20;
    private static final String MEDICO_GENERO = "Femenino";
    private static final String MEDICO_DIRECCION = "Duran";
    private static final String MEDICO_TELEFONO = "0991459625";
    private static final String MEDICO_CORREO = "nohePasaca@espol.edu.ec";

    private static final String SERVICIO_NOMBRE = "Psiquiatria";
    private static final String SERVICIO_DESCRIPCION = "Rama que trata problemas mentales";
    private static final double SERVICIO_COSTO = 45.5;
    private static final int SERVICIO_DURACION_MIN = 40;

    private static final int CONSULTA_DIA = 5;
    private static final int CONSULTA_MES = 5;
    private static final int CONSULTA_ANIO = 2002;
    private static final int CONSULTA_HORA = 12;
    private static final int CONSULTA_MINUTO = 5;

    private static final String DIAGNOSTICO = "dvasdv";
    private static final String TRATAMIENTO = "asdvas";

    public static void main(String[] args) {
        inicializar();

        Paciente paciente = sistemaAtencionMedica.obtenerPaciente(PACIENTE_NOMBRE);
        ServicioMedico servicioMedico = sistemaAtencionMedica.obtenerServicioMedico(SERVICIO_NOMBRE);
        Medico medico = sistemaAtencionMedica.obtenerMedico(MEDICO_NOMBRE);

        LocalDate fecha = LocalDate.of(CONSULTA_ANIO, CONSULTA_MES, CONSULTA_DIA);
        LocalTime hora = LocalTime.of(CONSULTA_HORA, CONSULTA_MINUTO);
        LocalDateTime fechaHora = LocalDateTime.of(fecha, hora);

        Consulta consulta = new Consulta(
                fechaHora,
                paciente,
                medico,
                servicioMedico,
                DIAGNOSTICO,
                TRATAMIENTO,
                List.of()
        );

        sistemaAtencionMedica.agendarConsulta(paciente, consulta);
    }

    public static void inicializar() {
        sistemaAtencionMedica = new SistemaAtencionMedico();

        Paciente paciente = new Paciente(
                PACIENTE_NOMBRE,
                PACIENTE_EDAD,
                PACIENTE_GENERO,
                PACIENTE_DIRECCION,
                PACIENTE_TELEFONO,
                PACIENTE_CORREO
        );

        Medico medico = new Medico(
                MEDICO_NOMBRE,
                MEDICO_EDAD,
                MEDICO_GENERO,
                MEDICO_DIRECCION,
                MEDICO_TELEFONO,
                MEDICO_CORREO
        );

        ServicioMedico servicioMedico = new ServicioMedico(
                SERVICIO_NOMBRE,
                SERVICIO_DESCRIPCION,
                SERVICIO_COSTO,
                SERVICIO_DURACION_MIN
        );

        sistemaAtencionMedica.agregarPaciente(paciente);
        sistemaAtencionMedica.agregarMedico(medico);
        sistemaAtencionMedica.agregarServicioMedico(servicioMedico);
    }
}
