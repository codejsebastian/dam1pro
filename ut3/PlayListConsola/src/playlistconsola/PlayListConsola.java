
package playlistconsola;

import java.util.Scanner;
import java.awt.Robot;
import java.awt.event.KeyEvent;

public class PlayListConsola {

    // Constantes de estilo ANSI
    public static final String RESET = "\033[0m";
    public static final String NEGRITA = "\033[1m";
    public static final String CIAN = "\033[36m";
    public static final String VERDE = "\033[32m";
    public static final String AMARILLO = "\033[33m";
    public static final String ROJO = "\033[31m";
    public static final String MORADO = "\033[35m";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int MAX_CANCIONES = 20;

        String[] nombres = new String[MAX_CANCIONES];
        String[] artistas = new String[MAX_CANCIONES];
        double[] duraciones = new double[MAX_CANCIONES];
        int numCanciones = 5;

        // Datos iniciales
        nombres[0] = "Blinding Lights"; artistas[0] = "The Weeknd";    duraciones[0] = 3.5;
        nombres[1] = "STAY";            artistas[1] = "The Kid LAROI"; duraciones[1] = 2.4;
        nombres[2] = "As It Was";       artistas[2] = "Harry Styles";  duraciones[2] = 2.8;
        nombres[3] = "Starboy";         artistas[3] = "The Weeknd";    duraciones[3] = 3.9;
        nombres[4] = "Anti-Hero";       artistas[4] = "Taylor Swift";  duraciones[4] = 3.3;

        int opcion;
        do {
            limpiarPantalla();
            mostrarCabecera(numCanciones, MAX_CANCIONES);
            mostrarMenu();

            System.out.print(NEGRITA + "  Elige una opción: " + RESET);
            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    limpiarPantalla();
                    mostrarPlaylistTabla(nombres, artistas, duraciones, numCanciones);
                    pausar(sc);
                    break;
                case 2:
                    // Aquí iría insertarCancion(...)
                    mostrarMensajeExito("✓ Canción añadida correctamente.");
                    pausar(sc);
                    break;
                case 3:
                    // Aquí iría eliminarCancion(...)
                    limpiarPantalla();
                    mostrarMensajeError("✖ Posición no válida.");
                    pausar(sc);
                    break;
                case 6:
                    System.out.println(CIAN + "\n  Cerrando reproductor... ¡Hasta pronto!" + RESET);
                    break;
                default:
                    mostrarMensajeError("Opción incorrecta. Elige del 1 al 6.");
                    pausar(sc);
            }

        } while (opcion != 6);

        sc.close();
    }

    // --- MÉTODOS DE DISEÑO EN CONSOLA ---

  public static void limpiarPantalla() {
    /*
    for (int i = 0; i < 40; i++) {
        System.out.println();
    }
    */
    
    System.out.print("\033[H\033[2J");
    System.out.flush();
    
    /*
    try {
      Robot robot = new Robot();
      robot.keyPress(KeyEvent.VK_CONTROL);
      robot.keyPress(KeyEvent.VK_L);
      robot.keyRelease(KeyEvent.VK_L);
      robot.keyRelease(KeyEvent.VK_CONTROL);
      Thread.sleep(60); // Pausa breve para que NetBeans termine de borrar el panel
    } catch (Exception e) {
      // Respaldo con saltos de línea si falla
      for (int i = 0; i < 40; i++) {
        System.out.println();
      }
    }
    */
  }

    // Detiene la ejecución antes de limpiar pantalla para que el usuario lea el resultado
    public static void pausar(Scanner sc) {
        System.out.print(AMARILLO + "\n  Pulsa [ENTER] para volver al menú..." + RESET);
        sc.nextLine();
    }

    public static void mostrarCabecera(int actual, int max) {
        System.out.println(MORADO + NEGRITA);
        System.out.println("  ╔════════════════════════════════════════════════════╗");
        System.out.printf ("  ║        🎵 MI PLAYLIST FAVORITA (%2d/%2d) 🎵              ║\n", actual, max);
        System.out.println("  ╚════════════════════════════════════════════════════╝" + RESET);
    }

    public static void mostrarMenu() {
        System.out.println("  ┌────────────────────────────────────────────────────┐");
        System.out.println("  │  " + CIAN + "[1]" + RESET + " Mostrar playlist completa                     │");
        System.out.println("  │  " + CIAN + "[2]" + RESET + " Añadir canción                                │");
        System.out.println("  │  " + CIAN + "[3]" + RESET + " Eliminar canción                              │");
        System.out.println("  │  " + CIAN + "[4]" + RESET + " Modificar canción                             │");
        System.out.println("  │  " + CIAN + "[5]" + RESET + " Buscar por artista                            │");
        System.out.println("  │  " + ROJO + "[6]" + RESET + " Salir                                         │");
        System.out.println("  └────────────────────────────────────────────────────┘");
    }

    // Apartado 2 formateado como tabla profesional
    public static void mostrarPlaylistTabla(String[] nombres, String[] artistas, double[] duraciones, int numCanciones) {
        System.out.println(CIAN + NEGRITA + "\n  LISTADO DE REPRODUCCIÓN ACTUAL:" + RESET);
        System.out.println("  ╔════╦══════════════════════╦══════════════════╦══════════╗");
        System.out.println("  ║ " + NEGRITA + "# " + RESET + " ║ " + NEGRITA + "CANCIÓN             " + RESET + " ║ " + NEGRITA + "ARTISTA         " + RESET + " ║ " + NEGRITA + "DURACIÓN" + RESET + " ║");
        System.out.println("  ╠════╬══════════════════════╬══════════════════╬══════════╣");

        for (int i = 0; i < numCanciones; i++) {
            System.out.printf("  ║ %2d ║ %-20s ║ %-16s ║ %4.1f min ║\n",
                (i + 1),
                nombres[i],
                artistas[i],
                duraciones[i]
            );
        }

        System.out.println("  ╚════╩══════════════════════╩══════════════════╩══════════╝");
    }

    public static void mostrarMensajeExito(String msg) {
        System.out.println("\n  " + VERDE + NEGRITA + msg + RESET);
    }

    public static void mostrarMensajeError(String msg) {
        System.out.println("\n  " + ROJO + NEGRITA + msg + RESET);
    }
}
