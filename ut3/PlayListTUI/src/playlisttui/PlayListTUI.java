
package playlisttui;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.gui2.dialogs.MessageDialog;
import com.googlecode.lanterna.gui2.dialogs.MessageDialogButton;
import com.googlecode.lanterna.gui2.dialogs.TextInputDialog;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;

import java.io.IOException;
import java.util.Arrays;

public class PlayListTUI {

    // Variables estáticas para compartir la interfaz gráfica en todos los métodos
    private static MultiWindowTextGUI gui;

    public static void main(String[] args) throws IOException {
        // 1. Inicializar la pantalla de Lanterna
        Terminal terminal = new DefaultTerminalFactory().createTerminal();
        Screen screen = new TerminalScreen(terminal);
        screen.startScreen();

        // Fondo azul clásico estilo TUI
        gui = new MultiWindowTextGUI(screen, new DefaultWindowManager(), new EmptySpace(TextColor.ANSI.BLUE));

        // 2. Datos de la actividad (Apartado 1)
        final int MAX_CANCIONES = 20;
        String[] nombres = new String[MAX_CANCIONES];
        String[] artistas = new String[MAX_CANCIONES];
        double[] duraciones = new double[MAX_CANCIONES];
        int[] numCanciones = {5}; // Usamos un array de 1 elemento para actualizarlo desde las acciones del menú

        nombres[0] = "Blinding Lights"; artistas[0] = "The Weeknd";    duraciones[0] = 3.5;
        nombres[1] = "STAY";            artistas[1] = "The Kid LAROI"; duraciones[1] = 2.4;
        nombres[2] = "As It Was";       artistas[2] = "Harry Styles";  duraciones[2] = 2.8;
        nombres[3] = "Starboy";         artistas[3] = "The Weeknd";    duraciones[3] = 3.9;
        nombres[4] = "Anti-Hero";       artistas[4] = "Taylor Swift";  duraciones[4] = 3.3;

        // 3. Crear la ventana principal con menú navegable con flechas
        BasicWindow ventanaPrincipal = new BasicWindow("🎵 MI PLAYLIST FAVORITA 🎵");
        ventanaPrincipal.setHints(Arrays.asList(Window.Hint.CENTERED));

        Panel panel = new Panel();
        panel.setLayoutManager(new LinearLayout(Direction.VERTICAL));
        panel.addComponent(new Label("Usa las flechas [↑/↓] y [ENTER] para elegir:\n"));

        // Menú interactivo con selector visual
        ActionListBox menu = new ActionListBox(new TerminalSize(42, 7));

        menu.addItem("1. Mostrar playlist completa", () -> {
            mostrarPlaylist(nombres, artistas, duraciones, numCanciones[0]);
        });

        menu.addItem("2. Añadir canción", () -> {
            numCanciones[0] = insertarCancion(nombres, artistas, duraciones, numCanciones[0]);
        });

        menu.addItem("3. Eliminar canción", () -> {
            numCanciones[0] = eliminarCancion(nombres, artistas, duraciones, numCanciones[0]);
        });

        menu.addItem("4. Modificar canción", () -> {
            MessageDialog.showMessageDialog(gui, "Info", "Aquí irá la lógica del Apartado 5.");
        });

        menu.addItem("5. Buscar por artista", () -> {
            buscarPorArtista(nombres, artistas, duraciones, numCanciones[0]);
        });

        menu.addItem("6. Salir", () -> {
            ventanaPrincipal.close();
        });

        panel.addComponent(menu);
        ventanaPrincipal.setComponent(panel);

        // Arranca la interfaz y espera hasta que se cierre la ventanaPrincipal
        gui.addWindowAndWait(ventanaPrincipal);
        screen.stopScreen();
    }

    // --- APARTADO 2: MOSTRAR PLAYLIST ---
    public static void mostrarPlaylist(String[] nombres, String[] artistas, double[] duraciones, int numCanciones) {
        if (numCanciones == 0) {
            MessageDialog.showMessageDialog(gui, "Aviso", "La playlist está vacía.");
            return;
        }

        String listado = "Canciones: " + numCanciones + "/" + nombres.length + "\n\n";
        for (int i = 0; i < numCanciones; i++) {
            listado += String.format("%2d. %-18s | %-14s | %.1f min\n",
                    (i + 1), nombres[i], artistas[i], duraciones[i]);
        }

        MessageDialog.showMessageDialog(gui, "==== MI PLAYLIST ====", listado);
    }

    // --- APARTADO 3: INSERTAR CANCIÓN ---
    public static int insertarCancion(String[] nombres, String[] artistas, double[] duraciones, int numCanciones) {
        if (numCanciones >= nombres.length) {
            MessageDialog.showMessageDialog(gui, "Error", "La playlist está llena.");
            return numCanciones;
        }

        String nombre = TextInputDialog.showDialog(gui, "Añadir Canción", "Nombre de la canción:", "");
        if (nombre == null || nombre.trim().isEmpty()) return numCanciones;

        String artista = TextInputDialog.showDialog(gui, "Añadir Canción", "Artista:", "");
        if (artista == null || artista.trim().isEmpty()) return numCanciones;

        String durStr = TextInputDialog.showDialog(gui, "Añadir Canción", "Duración (min):", "3.0");
        if (durStr == null) return numCanciones;

        String posStr = TextInputDialog.showDialog(gui, "Añadir Canción",
                "Posición donde insertar (1 - " + (numCanciones + 1) + "):", String.valueOf(numCanciones + 1));
        if (posStr == null) return numCanciones;

        try {
            double duracion = Double.parseDouble(durStr.replace(',', '.'));
            int posUsuario = Integer.parseInt(posStr);

            if (posUsuario < 1 || posUsuario > numCanciones + 1) {
                MessageDialog.showMessageDialog(gui, "Error", "Posición fuera de rango.");
                return numCanciones;
            }

            int idx = posUsuario - 1;
            for (int i = numCanciones; i > idx; i--) {
                nombres[i] = nombres[i - 1];
                artistas[i] = artistas[i - 1];
                duraciones[i] = duraciones[i - 1];
            }

            nombres[idx] = nombre.trim();
            artistas[idx] = artista.trim();
            duraciones[idx] = duracion;
            numCanciones++;

            MessageDialog.showMessageDialog(gui, "Éxito",
                    "✓ Canción añadida en posición " + posUsuario + " (" + numCanciones + "/" + nombres.length + ")");

        } catch (NumberFormatException e) {
            MessageDialog.showMessageDialog(gui, "Error", "Formato numérico no válido.");
        }

        return numCanciones;
    }

    // --- APARTADO 4: ELIMINAR CANCIÓN ---
    public static int eliminarCancion(String[] nombres, String[] artistas, double[] duraciones, int numCanciones) {
        if (numCanciones == 0) {
            MessageDialog.showMessageDialog(gui, "Error", "No hay canciones para eliminar.");
            return numCanciones;
        }

        String posStr = TextInputDialog.showDialog(gui, "Eliminar Canción",
                "Posición a eliminar (1 - " + numCanciones + "):", "1");
        if (posStr == null) return numCanciones;

        try {
            int posUsuario = Integer.parseInt(posStr);
            if (posUsuario < 1 || posUsuario > numCanciones) {
                MessageDialog.showMessageDialog(gui, "Error", "Posición incorrecta.");
                return numCanciones;
            }

            int idx = posUsuario - 1;
            String eliminada = nombres[idx] + " (" + artistas[idx] + ")";

            for (int i = idx; i < numCanciones - 1; i++) {
                nombres[i] = nombres[i + 1];
                artistas[i] = artistas[i + 1];
                duraciones[i] = duraciones[i + 1];
            }
            numCanciones--;

            MessageDialog.showMessageDialog(gui, "Eliminada",
                    "✓ \"" + eliminada + "\" eliminada.\nPlaylist: " + numCanciones + "/" + nombres.length);

        } catch (NumberFormatException e) {
            MessageDialog.showMessageDialog(gui, "Error", "Debes introducir un número.");
        }

        return numCanciones;
    }

    // --- APARTADO 6: BUSCAR POR ARTISTA ---
    public static void buscarPorArtista(String[] nombres, String[] artistas, double[] duraciones, int numCanciones) {
        String buscado = TextInputDialog.showDialog(gui, "Buscar por Artista", "Introduce el nombre del artista:", "");
        if (buscado == null || buscado.trim().isEmpty()) return;

        String resultado = "";
        int encontrados = 0;

        for (int i = 0; i < numCanciones; i++) {
            if (artistas[i].equalsIgnoreCase(buscado.trim())) {
                encontrados++;
                resultado += encontrados + ". " + nombres[i] + " (" + duraciones[i] + " min)\n";
            }
        }

        if (encontrados == 0) {
            MessageDialog.showMessageDialog(gui, "Sin resultados", "No hay canciones de " + buscado);
        } else {
            MessageDialog.showMessageDialog(gui, "Canciones de " + buscado, resultado);
        }
    }
}
