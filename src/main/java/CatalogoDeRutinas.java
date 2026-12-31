import java.io.*;

public class CatalogoDeRutinas {
    private Rutina[] rutinas;
    private int numRutinas;

    /**
     * Inicializa el catálogo de rutinas con la capacidad máxima
     * @param maxRutinasEnCatalogo número máximo de rutinas que se permiten
     */
    public CatalogoDeRutinas(int maxRutinasEnCatalogo) {
        this.rutinas = new Rutina[maxRutinasEnCatalogo];
        this.numRutinas = 0;

    }

    /**
     * Agrega una rutina al catálogo, además si este está completo muestra un mensaje de error
     * @param rutina una rutina que se quiere agregar
     * @return true si se ha añadido y false si el catálogo está lleno
     */
    public boolean agregarRutina(Rutina rutina) {
        if (catalogoCompleto()){
            System.out.println("Error: el catálogo de rutinas está completo");
            return false;
        }

        rutinas[numRutinas] = rutina;
        numRutinas++;
        return true;
    }

    /**
     * Busca rutinas cuyo nombre contenga el texto indicado sin distinguir mayúsculas
     * @param texto el texto a buscar dentro del nombre de la rutina
     * @return un array con todas las rutinas
     */
    public Rutina[] buscarRutinaPorNombre(String texto) {
       String buscado = texto.toLowerCase();
       int contador = 0;
       for (int i = 0; i < numRutinas; i++){
           if (rutinas[i].getNombre().toLowerCase().contains(buscado)){
               contador++;
           }
       }
       Rutina[] resultado = new Rutina[contador];
       int pos = 0;

       for (int i = 0; i < numRutinas; i++){
           if ( rutinas[i].getNombre().toLowerCase().contains(buscado)){
               resultado[pos] = rutinas[i];
               pos++;
           }
       }
       return resultado;
    }

    /**
     * Guarda todas las rutinas del catálogo en un archivo de texto
     * @param nombreArchivo nombre del archivo que sale
     * @throws IOException si ocurre un error al escribir en el archivo
     */
    public void guardarRutinasEnArchivo(String nombreArchivo) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nombreArchivo))){
            for ( int i = 0; i < numRutinas; i++){
                bw.write(rutinas[i].toRawString());
                bw.newLine();
            }
        }
    }

    /**
     * Carga las rutinas desde un archivo de texto y las añade al catálogo
     * @param nombreArchivo nombre del archivo de entrada
     * @param maxEjercicios número máximo de ejercicios por rutina
     * @param maxEstiramientos número máximo de estiramientos por cada rutina
     * @throws IOException si ocurre un error al leer el archivo
     */
    public void cargarRutinasDeArchivo(String nombreArchivo, int maxEjercicios, int maxEstiramientos) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))){
            String linea;

            while ((linea = br.readLine()) != null){
                if ( linea.trim().isEmpty()){
                    continue;
                } if (catalogoCompleto()){
                    break;
                }

                String[] partes = linea.split(";");
                Rutina rutina = new Rutina(partes[0], maxEjercicios, maxEstiramientos);
                agregarRutina(rutina);
            }
        }
    }

    /**
     * Comprueba que el catálogo de rutinas esté completo
     * @return true si no caben más rutinas, false en caso contrario
     */
    public boolean catalogoCompleto() {
        return numRutinas == rutinas.length;

    }

    /**
     * Devuelve el número de rutinas que existen en el catálogo
     * @return cantidad actual de rutinas en el catálogo
     */
    public int numRutinas() {
        return numRutinas;

    }

    /**
     * Elimina una rutina del catálogo y desplaza las restantes para eliminar huecos
     * @param seleccionada rutina que se quiere eliminar
     */
    public void eliminarRutina(Rutina seleccionada) {
        int pos = -1;
        for (int i = 0; i < numRutinas; i++){
            if (rutinas[i].equals(seleccionada)){
                pos = i;
                break;
            }
        }
        if (pos != -1){
            for (int i = pos; i < numRutinas - 1; i++){
                rutinas[i] = rutinas[i+1];
            }
            rutinas[numRutinas - 1] = null;
            numRutinas--;
        }
    }
}
