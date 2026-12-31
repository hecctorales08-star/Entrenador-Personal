
public class Main {
    public static void main(String[] args) {
        // Comprueba los argumentos de la línea de comandos y lanza la interfaz de usuario

        // Comprobar que se han introducido tres o cuatro argumentos
        if (args.length != 3 && args.length != 4) {
            System.out.println("Error: Debes introducir tres o cuatro argumentos.");
            System.out.println("Uso: java Main <maxEjercicios> <maxEstiramientos> <maxRutinasEnCatalogo> [archivoRutinas]");
            return;
        }

        int maxEjercicios;
        int maxEstiramientos;
        int maxRutinasEnCatalogo;

        // Validar el primer argumento
        // Validar el primer argumento
        try {
            maxEjercicios = Integer.parseInt(args[0]);

            if (maxEjercicios <= 0) {
                System.out.println("Error: El número máximo de ejercicios debe ser mayor que cero.");
                System.out.println("Uso: java Main <maxEjercicios> <maxEstiramientos> <maxRutinasEnCatalogo> [archivoRutinas]");
                return;
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: El primer argumento debe ser un número entero.");
            System.out.println("Uso: java Main <maxEjercicios> <maxEstiramientos> <maxRutinasEnCatalogo> [archivoRutinas]");
            return;
        }

        // Validar el segundo argumento
        try {
            maxEstiramientos = Integer.parseInt(args[1]);

            if (maxEstiramientos <= 0) {
                System.out.println("Error: El número máximo de estiramientos debe ser mayor que cero.");
                System.out.println("Uso: java Main <maxEjercicios> <maxEstiramientos> <maxRutinasEnCatalogo> [archivoRutinas]");
                return;
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: El segundo argumento debe ser un número entero.");
            System.out.println("Uso: java Main <maxEjercicios> <maxEstiramientos> <maxRutinasEnCatalogo> [archivoRutinas]");
            return;
        }

        // Validar el tercer argumento
        try {
            maxRutinasEnCatalogo = Integer.parseInt(args[2]);

            if (maxRutinasEnCatalogo <= 0) {
                System.out.println("Error: El número máximo de rutinas debe ser mayor que cero.");
                System.out.println("Uso: java Main <maxEjercicios> <maxEstiramientos> <maxRutinasEnCatalogo> [archivoRutinas]");
                return;
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: El tercer argumento debe ser un número entero.");
            System.out.println("Uso: java Main <maxEjercicios> <maxEstiramientos> <maxRutinasEnCatalogo> [archivoRutinas]");
            return;
        }

        // Crear e iniciar la interfaz de usuario
        InterfazUsuario interfaz;

        if (args.length == 4) {
            interfaz = new InterfazUsuario(
                    maxEjercicios,
                    maxEstiramientos,
                    maxRutinasEnCatalogo,
                    args[3]
            );
        } else {
            interfaz = new InterfazUsuario(
                    maxEjercicios,
                    maxEstiramientos,
                    maxRutinasEnCatalogo
            );
        }

        interfaz.iniciar();
    }
}

