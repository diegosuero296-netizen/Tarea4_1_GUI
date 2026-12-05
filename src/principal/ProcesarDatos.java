package principal;

/**
 * Clase de procesamiento de los datos de un participante.
 * Los atributos son privados (encapsulamiento); el acceso se hace
 * únicamente mediante los métodos públicos.
 */
public class ProcesarDatos {

    // Atributos privados: datos del participante
    private String matricula;
    private String nombres;
    private String apellidos;
    private String cuatrimestre;

    /** Constructor: inicia todos los datos vacíos. */
    public ProcesarDatos() {
        this.matricula = "";
        this.nombres = "";
        this.apellidos = "";
        this.cuatrimestre = "";
    }

    /** Recibe los datos desde la GUI y los almacena en los atributos privados. */
    public void capturarDatos(String matricula, String nombres,
                              String apellidos, String cuatrimestre) {
        this.matricula = limpiar(matricula);
        this.nombres = limpiar(nombres);
        this.apellidos = limpiar(apellidos);
        this.cuatrimestre = limpiar(cuatrimestre);
    }

    /** Indica si ya se capturaron datos (matrícula no vacía). */
    public boolean hayDatos() {
        return !matricula.isEmpty();
    }

    /** Devuelve los datos en formato legible para mostrarlos en un diálogo. */
    public String presentarDatos() {
        if (!hayDatos()) {
            return "Aún no se han capturado datos.";
        }
        return "Matrícula: " + matricula + "\n"
             + "Nombres: " + nombres + "\n"
             + "Apellidos: " + apellidos + "\n"
             + "Cuatrimestre: " + cuatrimestre;
    }

    /** Método auxiliar: evita valores nulos y quita espacios sobrantes. */
    private String limpiar(String texto) {
        return (texto == null) ? "" : texto.trim();
    }
}