public class ServicioMedico {
    private static final double MIN_COST = 0.0;
    private static final int MIN_DURATION_MINUTES = 0;

    private String nombre;
    private String descripcion;
    private double costo;
    private int duracion;

    public ServicioMedico(String nombre, String descripcion, double costo, int duracion) {
        setNombre(nombre);
        setDescripcion(descripcion);
        // Validaciones centralizadas en setters (Self Encapsulate Field)
        setCosto(costo);
        setDuracion(duracion);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        if (costo < MIN_COST) {
            throw new IllegalArgumentException("El costo no puede ser menor a " + MIN_COST);
        }
        this.costo = costo;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        if (duracion < MIN_DURATION_MINUTES) {
            throw new IllegalArgumentException("La duracion no puede ser menor a " + MIN_DURATION_MINUTES);
        }
        this.duracion = duracion;
    }
}
