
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
            java.io.File f = new java.io.File(archivoRutinas);
            if (!f.exists()) {
                System.out.println("Error al cargar el archivo.");
            } else {
                try {
                    catalogo.cargarRutinasDeArchivo(archivoRutinas, maxEjercicios, maxEstiramientos);
                    System.out.println("Rutinas cargadas correctamente.");
                } catch (Exception e) {
                    System.out.println("Error al cargar el archivo.");
                }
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
            System.out.println("--- Menú Principal ---");
            System.out.println("1. Agregar Rutina");
            System.out.println("2. Consultar/Editar Rutina");
            System.out.println("3. Planificar Entrenamientos");
            System.out.println("4. Guardar Rutinas");
            System.out.println("5. Cargar Rutinas");
            System.out.println("6. Guardar Plan Semanal");
            System.out.println("7. Salir");
            System.out.println();
            opcion = Utilidades.leerNumero(scanner, "Elige una opción: ", 1, 7);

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

                case 7:
                    break;

                default:
                    System.out.println("Opción no válida. Inténtalo de nuevo.");
            }

        } while (opcion != 7);
    }

    private void agregarRutina(Scanner scanner) {
        String nombre = Utilidades.leerCadena(scanner, "Nombre de la rutina: ");
        Rutina rutina = new Rutina(nombre, maxEjercicios, maxEstiramientos);

        System.out.println("Introduce los ejercicios (una línea por ejercicio, escribe 'fin' para terminar): ");
        while (true) {
            if (!scanner.hasNextLine()) break;
            String ejercicio = scanner.nextLine().trim();
            if (ejercicio.equalsIgnoreCase("fin")) break;
            if (!ejercicio.isEmpty()) {
                rutina.agregarEjercicio(ejercicio);
            }
        }

        System.out.println("Introduce los estiramientos (una línea por estiramiento, escribe 'fin' para terminar): ");
        while (true) {
            if (!scanner.hasNextLine()) break;
            String estiramiento = scanner.nextLine().trim();
            if (estiramiento.equalsIgnoreCase("fin")) break;
            if (!estiramiento.isEmpty()) {
                rutina.agregarEstiramiento(estiramiento);
            }
        }

        if (catalogo.agregarRutina(rutina)) {
            System.out.println("¡Rutina agregada exitosamente!");
        } else {
            System.out.println("No se pudo añadir la rutina.");
        }
    }

    private void consultarRutina(Scanner scanner) {
        Rutina seleccionada = buscarRutinaPorNombre(scanner);
        if (seleccionada != null) {
            editarRutina(scanner, seleccionada);
        }
    }

        private Rutina buscarRutinaPorNombre(Scanner scanner) {
            String texto = Utilidades.leerCadena(scanner, "Introduce el texto de la rutina a buscar (-FIN- para volver): ");
            if (texto.equalsIgnoreCase("-FIN-")) {
                return null;
            }

            Rutina[] encontradas = catalogo.buscarRutinaPorNombre(texto); // Si le cambiaste el nombre en tu línea 136, déjale el tuyo
            if (encontradas == null || encontradas.length == 0) {
                System.out.println("No se encontraron rutinas.");
                return null;
            }

            return seleccionarRutina(scanner, encontradas);
        }

        private void editarRutina(Scanner scanner, Rutina seleccionada) {
            System.out.println(seleccionada.toString());
            System.out.println("1. Añadir ejercicio");
            System.out.println("2. Añadir estiramiento");
            System.out.println("3. Eliminar rutina");
            System.out.println("4. Volver");
            int opcion = Utilidades.leerNumero(scanner, "Elige una opción: ", 1, 4);

            switch (opcion) {
                case 1:
                    String ejercicio = Utilidades.leerCadena(scanner, "Introduce el ejercicio a añadir: ");
                    if (!seleccionada.agregarEjercicio(ejercicio)) {
                        System.out.println("No se pudo agregar el ejercicio.");
                    }
                    break;
                case 2:
                    String estiramiento = Utilidades.leerCadena(scanner, "Introduce el estiramiento a añadir: ");
                    if (!seleccionada.agregarEstiramiento(estiramiento)) {
                        System.out.println("No se pudo agregar el estiramiento.");
                    }
                    break;
                case 3:
                    catalogo.eliminarRutina(seleccionada); // Si se llama distinto, usa Ctrl + Espacio tras "catalogo."
                    System.out.println("Rutina eliminada.");
                    break;
                case 4:
                    break;
            }
        }

    private Rutina seleccionarRutina(Scanner scanner, Rutina[] rutinas) {
        System.out.println("Rutinas encontradas:");
        for (int i = 0; i < rutinas.length; i++) {
            System.out.println((i + 1) + ". " + rutinas[i].getNombre());
        }
        int indice = Utilidades.leerNumero(scanner, "Elige una rutina: ", 1, rutinas.length);
        return rutinas[indice - 1];
    }

    private void planificarEntrenamientos(Scanner scanner) {
        System.out.println("Planificación de entrenamientos para la semana:");
        System.out.println(planificador.toString());

        int dia = Utilidades.leerDiaDeLaSemana(scanner, "Introduce el día de la semana (L, M, X, J, V, S, D): ");
        Rutina seleccionada = buscarRutinaPorNombre(scanner);
        if (seleccionada == null) {
            return;
        }

        planificador.agregarEntrenamiento(dia, seleccionada);
        System.out.println("Rutina planificada para " + Utilidades.posicionADiaSemana(dia));
    }

    private void guardarRutinas(Scanner scanner) {
        String archivo = Utilidades.leerCadena(scanner, "Introduce el nombre del archivo donde guardar las rutinas: ");
        try {
            catalogo.guardarRutinasEnArchivo(archivo);
            System.out.println("Rutinas guardadas en " + archivo);
        } catch (Exception e) {
            System.out.println("Error al guardar el archivo.");
        }
    }

    private void cargarRutinas(Scanner scanner) {
        String archivo = Utilidades.leerCadena(scanner, "Introduce la ruta del archivo de donde cargar las rutinas: ");
        try {
            catalogo.cargarRutinasDeArchivo(archivo, maxEjercicios, maxEstiramientos);
            System.out.println("Rutinas cargadas desde " + archivo);
        } catch (Exception e) {
            System.out.println("Error al cargar el archivo.");
        }
    }

    private void guardarPlanSemanal(Scanner scanner) {
        String archivo = Utilidades.leerCadena(scanner, "Introduce el nombre del archivo donde guardar el plan semanal: ");
        try {
            planificador.guardarPlanEnArchivo(archivo);
            System.out.println("Plan semanal guardado en " + archivo);
        } catch (Exception e) {
            System.out.println("Error al guardar el archivo.");
        }
    }
    }


