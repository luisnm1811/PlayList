import java.util.Scanner;

public class Main {
    private static final Scanner entrada = new Scanner(System.in);
    private static final ListaReproduccion playlist = new ListaReproduccion();

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Selecciona una opción: ");
            try {
                switch (opcion) {
                    case 1 -> agregarInicio();
                    case 2 -> agregarFinal();
                    case 3 -> agregarDespuesDe();
                    case 4 -> playlist.mostrarLista();
                    case 5 -> playlist.buscarPorTitulo(leerTexto("Título a buscar: "));
                    case 6 -> playlist.buscarPorArtista(leerTexto("Artista a buscar: "));
                    case 7 -> eliminarPorId();
                    case 8 -> eliminarPorTitulo();
                    case 9 -> actualizarCancion();
                    case 10 -> playlist.avanzarCancion();
                    case 11 -> playlist.mostrarCancionActual();
                    case 12 -> playlist.mostrarDuracionTotal();
                    case 0 -> System.out.println("¡Hasta pronto!");
                    default -> System.out.println("Opción no válida.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
            System.out.println();
        } while (opcion != 0);
        entrada.close();
    }

    private static void mostrarMenu() {
        System.out.println("===== GESTOR DE PLAYLIST MUSICAL =====");
        System.out.println("1. Agregar canción al inicio (Reproducir siguiente)");
        System.out.println("2. Agregar canción al final (Agregar a la cola)");
        System.out.println("3. Insertar después de una canción por ID");
        System.out.println("4. Mostrar playlist");
        System.out.println("5. Buscar por título");
        System.out.println("6. Buscar por artista");
        System.out.println("7. Eliminar por ID");
        System.out.println("8. Eliminar por título");
        System.out.println("9. Actualizar canción por ID");
        System.out.println("10. Avanzar a la siguiente canción");
        System.out.println("11. Mostrar canción actual");
        System.out.println("12. Mostrar duración total");
        System.out.println("0. Salir");
    }

    private static Cancion capturarCancion() {
        int id = leerEntero("ID: ");
        String titulo = leerTexto("Título: ");
        String artista = leerTexto("Artista: ");
        int duracion = leerEntero("Duración en segundos: ");
        return new Cancion(id, titulo, artista, duracion);
    }

    private static void agregarInicio() {
        playlist.insertarInicio(capturarCancion());
        System.out.println("Canción agregada al inicio.");
    }

    private static void agregarFinal() {
        playlist.insertarFinal(capturarCancion());
        System.out.println("Canción agregada al final.");
    }

    private static void agregarDespuesDe() {
        int id = leerEntero("ID de la canción de referencia: ");
        Cancion nueva = capturarCancion();
        if (playlist.insertarDespuesDeId(id, nueva)) System.out.println("Canción insertada correctamente.");
        else System.out.println("No existe la canción de referencia.");
    }

    private static void eliminarPorId() {
        int id = leerEntero("ID que deseas eliminar: ");
        System.out.println(playlist.eliminarPorId(id) ? "Canción eliminada." : "No se encontró el ID.");
    }

    private static void eliminarPorTitulo() {
        String titulo = leerTexto("Título exacto que deseas eliminar: ");
        System.out.println(playlist.eliminarPorTitulo(titulo) ? "Canción eliminada." : "No se encontró el título.");
    }

    private static void actualizarCancion() {
        int id = leerEntero("ID de la canción a actualizar: ");
        String titulo = leerTexto("Nuevo título: ");
        String artista = leerTexto("Nuevo artista: ");
        int duracion = leerEntero("Nueva duración en segundos: ");
        System.out.println(playlist.actualizarPorId(id, titulo, artista, duracion)
                ? "Canción actualizada." : "No se encontró el ID.");
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = entrada.nextLine();
            try { return Integer.parseInt(linea.trim()); }
            catch (NumberFormatException e) { System.out.println("Ingresa un número entero válido."); }
        }
    }

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return entrada.nextLine().trim();
    }
}
