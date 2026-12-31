
import java.util.Scanner;

public class InterfazUsuario {
    private CatalogoDeRutinas catalogo;
    private PlanificadorSemanal planificador;
    private int maxEjercicios;
    private int maxEstiramientos;

    public InterfazUsuario(int maxEjercicios, int maxEstiramientos, int maxRutinasEnCatalogo) {
        // Inicialización de la herramienta de entrenamiento
        this.maxEjercicios = maxEjercicios;
        this.maxEstiramientos = maxEstiramientos;

        this.catalogo = new CatalogoDeRutinas(maxRutinasEnCatalogo);
        this.planificador = new PlanificadorSemanal();
    }

    public InterfazUsuario(int maxEjercicios, int maxEstiramientos, int maxRutinasEnCatalogo, String archivoRutinas) {
        this(maxEjercicios, maxEstiramientos, maxRutinasEnCatalogo);

        // Cargar las rutinas predefinidas al iniciar la aplicación
        if (archivoRutinas != null && !archivoRutinas.isEmpty()) {
            try {
                catalogo.cargarRutinasDeArchivo(archivoRutinas, maxEjercicios, maxEstiramientos);
                System.out.println("Rutinas cargadas correctamente.");
            } catch (Exception e) {
                System.out.println("No se pudieron cargar las rutinas: " + e.getMessage());
            }
        }
    }

    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        menuPrincipal(scanner);
        scanner.close();
    }

    private void menuPrincipal(Scanner scanner) {
        // Muestra el menú principal y gestiona la entrada del usuario para dirigirlo a la opción seleccionada

        int opcion;

        do {
            System.out.println("\n================================");
            System.out.println("     GESTOR DE ENTRENAMIENTOS");
            System.out.println("================================");
            System.out.println("1. Agregar una rutina");
            System.out.println("2. Consultar y editar una rutina");
            System.out.println("3. Planificar entrenamientos");
            System.out.println("4. Guardar rutinas");
            System.out.println("5. Cargar rutinas");
            System.out.println("6. Guardar plan semanal");
            System.out.println("0. Salir");
            System.out.println("================================");
            System.out.print("Selecciona una opción: ");

            while (!scanner.hasNextInt()) {
                if (!scanner.hasNextLine()){
                    return;
                }
                System.out.println("Por favor, introduce un número válido.");
                scanner.nextLine();
                System.out.print("Selecciona una opción: ");
            }

            opcion = scanner.nextInt();
            if (scanner.hasNextLine()){
                scanner.nextLine();
            }

            switch (opcion) {
                case 1:
                    agregarRutina(scanner);
                    break;

                case 2:
                    consultarRutina(scanner);
                    break;

                case 3:
                    planificarEntrenamientos(scanner);
                    break;

                case 4:
                    guardarRutinas(scanner);
                    break;

                case 5:
                    cargarRutinas(scanner);
                    break;

                case 6:
                    guardarPlanSemanal(scanner);
                    break;

                case 0:
                    System.out.println("Saliendo del gestor de entrenamientos...");
                    break;

                default:
                    System.out.println("Opción no válida. Inténtalo de nuevo.");
            }

        } while (opcion != 0);
    }

    private void agregarRutina(Scanner scanner) {
        // Solicita al usuario los datos de la rutina y la añade al catálogo
    }

    private void consultarRutina(Scanner scanner) {
        // Busca una rutina por su nombre y activa el menú de edición
    }

    private Rutina buscarRutinaPorNombre(Scanner scanner) {
        // Solicita al usuario un texto para buscar y seleccionar una rutina por su nombre
        return null;
    }

    private void editarRutina(Scanner scanner, Rutina seleccionada) {
        // Pantalla de edición de rutina
    }

    private Rutina seleccionarRutina(Scanner scanner, Rutina[] rutinas) {
        // Muestra las rutinas encontradas y solicita al usuario que elija una
        return null;
    }

    private void planificarEntrenamientos(Scanner scanner) {
        // Inicia el proceso de planificación de entrenamientos
    }

    private void guardarRutinas(Scanner scanner) {
        // Solicita al usuario un nombre de archivo y guarda las rutinas en ese archivo
    }

    private void cargarRutinas(Scanner scanner) {
        // Solicita al usuario un nombre de archivo y carga las rutinas desde ese archivo
    }

    private void guardarPlanSemanal(Scanner scanner) {
        // Solicita al usuario un nombre de archivo y guarda el plan semanal en ese archivo
    }
}

