import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class PlanificadorSemanal {
    private Rutina[] planSemanal;
    private static final String[] diasSemana = {"Lunes", "Martes", "Miércoles", "Jueves","Viernes", "Sábado", "Domingo"};

    /**
     * Inicializa con los 7 días que estan vacios el planificador personal
     */
    public PlanificadorSemanal() {
        this.planSemanal = new Rutina[7];
    }

    /**
     * Asigna a uno de los dias de la semana una rutina especifica
     * @param dia dia de la semana
     * @param rutina es la rutina que se quiere planificar ese mismo dia
     */
    public void agregarEntrenamiento(int dia, Rutina rutina) {
       if (dia >= 0 && dia < planSemanal.length){
           planSemanal[dia] = rutina;
       }
    }

    /**
     * Devuelve una representación en forma de tabla del planificador semanal
     * @return texto con el entrenamiento asignado a cada día de la semana
     */
    @Override
    public String toString() {
        String resultado = "";
        for ( int i = 0; i < planSemanal.length; i++){
            String nombre;
            if (planSemanal[i] == null){
                nombre = "Descanso";
            }
            else {
                nombre = planSemanal[i].getNombre();
            }
            resultado += diasSemana[i] + ": " + nombre + "\n";
        }
        return resultado;
    }

    /**
     * Guarda el planificador semanal en un archivo de texto
     * @param nombreArchivo nombre del archivo de salida
     * @throws IOException si ocurre un error al escribir en el archivo
     */
    public void guardarPlanEnArchivo(String nombreArchivo) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nombreArchivo))){
            bw.write(toString());
        }
    }
}
