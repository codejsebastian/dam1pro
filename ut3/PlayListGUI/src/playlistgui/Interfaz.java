package playlistgui;

import javax.swing.JOptionPane;
import java.awt.Dimension;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;

public class Interfaz {

    // Muestra un menú desplegable y devuelve el índice seleccionado (0 a N-1) o -1 si cierra
    public static int menuDesplegable(String titulo, String mensaje, String[] opciones) {
        Object seleccion = JOptionPane.showInputDialog(
            null,
            mensaje,
            titulo,
            JOptionPane.QUESTION_MESSAGE,
            null,
            opciones,
            opciones[0]
        );

        if (seleccion == null) return -1;

        for (int i = 0; i < opciones.length; i++) {
            if (opciones[i].equals(seleccion)) {
                return i;
            }
        }
        return -1;
    }
    
    // Muestra botones en fila y devuelve la posición elegida (0 a N-1) o -1 si cierra la ventana
    public static int menuBotones(String titulo, String mensaje, String[] opciones) {
        return JOptionPane.showOptionDialog(
            null,
            mensaje,
            titulo,
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.PLAIN_MESSAGE,
            null,
            opciones,
            opciones[0]
        );
    }

    // Muestra todas las opciones en una lista vertical y devuelve la posición elegida (0 a N-1)
    public static int menuLista(String titulo, String mensaje, String[] opciones) {
        JList<String> lista = new JList<>(opciones);
        lista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        lista.setSelectedIndex(0); // Deja marcada la primera opción por defecto
        lista.setFixedCellHeight(26); // Da aire entre filas para que sea más cómodo hacer clic
        lista.setPreferredSize(new Dimension(260, opciones.length * 26));

        // Agrupamos el texto superior y la lista vertical en el mismo cuadro de diálogo
        Object[] contenido = {mensaje, lista};

        int respuesta = JOptionPane.showConfirmDialog(
            null,
            contenido,
            titulo,
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (respuesta == JOptionPane.OK_OPTION) {
            return lista.getSelectedIndex();
        }
        return -1; // Si pulsa Cancelar o cierra la ventana con la X
    }
    
    // Pide un texto. Si pulsan Cancelar o dejan vacío, devuelve ""
    public static String pedirTexto(String titulo, String mensaje) {
        String texto = JOptionPane.showInputDialog(null, mensaje, titulo, JOptionPane.QUESTION_MESSAGE);
        return (texto == null) ? "" : texto.trim();
    }

    // Pide un número entero validando formato
    public static int pedirEntero(String titulo, String mensaje) {
        while (true) {
            String entrada = pedirTexto(titulo, mensaje);
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                mostrarError("Debes introducir un número entero válido.");
            }
        }
    }

    // Pide un número decimal (admite tanto punto como coma decimal)
    public static double pedirDouble(String titulo, String mensaje) {
        while (true) {
            String entrada = pedirTexto(titulo, mensaje).replace(',', '.');
            try {
                return Double.parseDouble(entrada);
            } catch (NumberFormatException e) {
                mostrarError("Debes introducir un número decimal válido (ej. 3.5).");
            }
        }
    }

    public static void mostrarMensaje(String titulo, String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, titulo, JOptionPane.INFORMATION_MESSAGE);
    }

    public static void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
