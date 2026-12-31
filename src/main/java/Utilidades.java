import java.util.Scanner;

/**
 * Clase con métodos de utilidad para la entrada de datos por teclado y el manejo de días de la semana.
 */
public class Utilidades {

    /**
     * Muestra un mensaje y lee la linea completa por teclado
     * @param teclado scanner para leer por teclado
     * @param s mensaje que se quiere mostrar al usuario
     * @return la cadena introducida por el usuario
     */
    public static String leerCadena(Scanner teclado, String s) {
        // Muestra un mensaje y lee una cadena (línea completa) por teclado
        System.out.print(s);
        return teclado.nextLine();
    }

    /**
     * Muestra un mensaje y leer un número entero dentro del rango
     * @param teclado scanner para leer por teclado
     * @param mensaje texto que se muestra al usuario
     * @param minimo valor mínimo permitido
     * @param maximo valor máximo permitido
     * @return número entero leído dentro del rango
     */
    public static int leerNumero(Scanner teclado, String mensaje, int minimo, int maximo) {
        // Muestra un mensaje y lee un número por teclado (si no es un número o está fuera de rango, vuelve a
        // solicitarlo)

        int numero = 0;
        boolean esCorrecto = false;

        do {
            System.out.print(mensaje);
            String texto = teclado.nextLine();
            try {
                numero = Integer.parseInt(texto);
                if (numero >= minimo && numero <= maximo){
                    esCorrecto = true;
                }
            } catch (NumberFormatException e) {
            }

        } while (!esCorrecto);
        return numero;

    }

    /**
     * Pide la inicial de uno de los dias de la semana hasta que sea válida y devuelve su posición
     * @param teclado scanner para leer por teclado
     * @param mensaje texto que se muestra al usuario
     * @return posición del día entre 0 y 6
     */
    public static int leerDiaDeLaSemana(Scanner teclado, String mensaje) {

        int posicion = -1;
        do {
            System.out.print(mensaje);
            String dia = teclado.nextLine();
            posicion = diaSemanaAPosicion(dia);

        } while (posicion == -1);
        return posicion;

    }


    /**
     * Convierte la inicial de un día (L,M,X,J,V,S,D) en su posición en el array
     * @param dia letra del día de la semana
     * @return posición del 0 al 6 y -1 si este no es válido
     */
    public static int diaSemanaAPosicion(String dia) {
        String[] diasSemana ={"L","M","X","J","V","S","D"};
        int posicion = -1;
        if (dia != null){
            String letra = dia.toUpperCase();
            for (int i = 0; i < diasSemana.length; i++){
                if(diasSemana[i].equals(letra)){
                    posicion = i;
                }
            }
        }
        return posicion;
    }


    /**
     * Convierte una posición en el nombre completo del día de la semana
     * @param pos posición del día (0 al 6)
     * @return nombre del día
     */
    public static String posicionADiaSemana(int pos) {
        String[] nombresDias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        String dia = "Desconocido";
        if (pos >= 0 && pos < nombresDias.length){
            dia = nombresDias[pos];
        }
        return dia;
    }
}
