
import java.util.Arrays;

public class Rutina {

    private String nombre;
    private String[] ejercicios;
    private String[] estiramientos;
    private int numEjercicios;
    private int numEstiramientos;
    private int maxEjercicios;
    private int maxEstiramientos;

    public Rutina(String nombre, int maxEjercicios, int maxEstiramientos) {
        this.nombre = nombre;
        this.maxEjercicios = maxEjercicios;
        this.maxEstiramientos = maxEstiramientos;

        this.ejercicios = new String[maxEjercicios];
        this.estiramientos = new String[maxEstiramientos];

        this.numEjercicios = 0;
        this.numEstiramientos = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public String[] getEjercicios() {
        return Arrays.copyOf(ejercicios, numEjercicios);
    }

    public String[] getEstiramientos() {
        return Arrays.copyOf(estiramientos, numEstiramientos);
    }

    public boolean agregarEjercicio(String ejercicio) {
        if (ejerciciosCompletos()) {
            System.out.println("Error: No se pueden añadir más ejercicios. La rutina está completa.");
            return false;
        }

        ejercicios[numEjercicios] = ejercicio;
        numEjercicios++;

        return true;
    }

    public boolean agregarEstiramiento(String estiramiento) {
        if (estiramientosCompletos()) {
            System.out.println("Error: No se pueden añadir más estiramientos. La rutina está completa.");
            return false;
        }

        estiramientos[numEstiramientos] = estiramiento;
        numEstiramientos++;

        return true;
    }

    public boolean ejerciciosCompletos() {
        return numEjercicios == maxEjercicios;
    }

    public boolean estiramientosCompletos() {
        return numEstiramientos == maxEstiramientos;
    }

    public int numEjercicios() {
        return numEjercicios;
    }

    public int numEstiramientos() {
        return numEstiramientos;
    }

    @Override
    public String toString() {
        String resultado = "Rutina: " + nombre + "\n";

        resultado += "Ejercicios:\n";
        for (int i = 0; i < numEjercicios; i++) {
            resultado += "- " + ejercicios[i] + "\n";
        }

        resultado += "Estiramientos:\n";
        for (int i = 0; i < numEstiramientos; i++) {
            resultado += "- " + estiramientos[i] + "\n";
        }

        return resultado;
    }

    public String toRawString() {
        String resultado = nombre + "\n";

        resultado += numEjercicios + "\n";
        for (int i = 0; i < numEjercicios; i++) {
            resultado += ejercicios[i] + "\n";
        }

        resultado += numEstiramientos + "\n";
        for (int i = 0; i < numEstiramientos; i++) {
            resultado += estiramientos[i] + "\n";
        }

        return resultado;
    }

    public int getMaxEjercicios() {
        return maxEjercicios;
    }

    public int getMaxEstiramientos() {
        return maxEstiramientos;
    }
}

