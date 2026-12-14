
package playlistgui;

public class PlayListGUI {

    public static void main(String[] args) {
        // Apartado 1: Declaración e inicialización
        final int MAX_CANCIONES = 20;

        String[] nombresCanciones = new String[MAX_CANCIONES];
        String[] artistasCanciones = new String[MAX_CANCIONES];
        double[] duracionesCanciones = new double[MAX_CANCIONES];

        int numCanciones = 5;

        // Carga inicial de datos
        nombresCanciones[0] = "Blinding Lights";
        artistasCanciones[0] = "The Weeknd";
        duracionesCanciones[0] = 3.5;

        nombresCanciones[1] = "STAY";
        artistasCanciones[1] = "The Kid LAROI";
        duracionesCanciones[1] = 2.4;

        nombresCanciones[2] = "As It Was";
        artistasCanciones[2] = "Harry Styles";
        duracionesCanciones[2] = 2.8;

        nombresCanciones[3] = "Starboy";
        artistasCanciones[3] = "The Weeknd";
        duracionesCanciones[3] = 3.9;

        nombresCanciones[4] = "Anti-Hero";
        artistasCanciones[4] = "Taylor Swift";
        duracionesCanciones[4] = 3.3;

        // Apartado 7: Menú principal
        String[] opcionesMenu = {
            "1. Mostrar playlist completa",
            "2. Añadir canción",
            "3. Eliminar canción",
            "4. Modificar canción",
            "5. Buscar por artista",
            "6. Salir"
        };

        int opcion;

        do {
            opcion = Interfaz.menuLista(
                "MI PLAYLIST (" + numCanciones + "/" + MAX_CANCIONES + ")",
                "Elige una opción:",
                opcionesMenu
            );

            switch (opcion) {
                case 0:
                    mostrarPlaylist(nombresCanciones, artistasCanciones, duracionesCanciones, numCanciones);
                    break;
                case 1:
                    numCanciones = insertarCancion(nombresCanciones, artistasCanciones, duracionesCanciones, numCanciones);
                    break;
                case 2:
                    numCanciones = eliminarCancion(nombresCanciones, artistasCanciones, duracionesCanciones, numCanciones);
                    break;
                case 3:
                    modificarCancion(nombresCanciones, artistasCanciones, duracionesCanciones, numCanciones);
                    break;
                case 4:
                    buscarPorArtista(nombresCanciones, artistasCanciones, duracionesCanciones, numCanciones);
                    break;
            }

        } while (opcion != 5 && opcion != -1);

        Interfaz.mostrarMensaje("Mi Playlist", "¡Hasta la próxima!");
    }

    // Método auxiliar para construir el texto de la lista (reutilizable en Mostrar, Eliminar y Modificar)
    public static String generarTextoPlaylist(String[] nombres, String[] artistas, double[] duraciones, int numCanciones) {
        if (numCanciones == 0) {
            return "La playlist está vacía.";
        }
        String texto = "Canciones en la playlist: " + numCanciones + "/" + nombres.length + "\n\n";
        for (int i = 0; i < numCanciones; i++) {
            texto += (i + 1) + ". " + nombres[i] + "  |  " + artistas[i] + "  |  " + duraciones[i] + " min\n";
        }
        return texto;
    }

    // Apartado 2: Mostrar la playlist
    public static void mostrarPlaylist(String[] nombres, String[] artistas, double[] duraciones, int numCanciones) {
        String listado = generarTextoPlaylist(nombres, artistas, duraciones, numCanciones);
        Interfaz.mostrarMensaje("==== MI PLAYLIST ====", listado);
    }

    // Apartado 3: Insertar una nueva canción
    public static int insertarCancion(String[] nombres, String[] artistas, double[] duraciones, int numCanciones) {
        if (numCanciones >= nombres.length) {
            Interfaz.mostrarError("La playlist está llena (" + nombres.length + "/" + nombres.length + ").");
            return numCanciones;
        }

        String tituloVentana = "==== AÑADIR CANCIÓN ====";
        String nuevoNombre = Interfaz.pedirTexto(tituloVentana, "Introduce el nombre de la canción:");
        if (nuevoNombre.isEmpty()) return numCanciones; // Si cancela o deja vacío

        String nuevoArtista = Interfaz.pedirTexto(tituloVentana, "Introduce el artista:");
        if (nuevoArtista.isEmpty()) return numCanciones;

        double nuevaDuracion = Interfaz.pedirDouble(tituloVentana, "Introduce la duración (min):");

        int posUsuario;
        do {
            posUsuario = Interfaz.pedirEntero(
                tituloVentana,
                "Introduce la posición donde insertar (1 - " + (numCanciones + 1) + "):"
            );
            if (posUsuario < 1 || posUsuario > numCanciones + 1) {
                Interfaz.mostrarError("Posición inválida. Debe estar entre 1 y " + (numCanciones + 1));
            }
        } while (posUsuario < 1 || posUsuario > numCanciones + 1);

        int indiceInsertar = posUsuario - 1;

        // Desplazamiento hacia la derecha desde el final hasta indiceInsertar
        for (int i = numCanciones; i > indiceInsertar; i--) {
            nombres[i] = nombres[i - 1];
            artistas[i] = artistas[i - 1];
            duraciones[i] = duraciones[i - 1];
        }

        // Insertamos el nuevo elemento
        nombres[indiceInsertar] = nuevoNombre;
        artistas[indiceInsertar] = nuevoArtista;
        duraciones[indiceInsertar] = nuevaDuracion;
        numCanciones++;

        Interfaz.mostrarMensaje(
            tituloVentana,
            "✓ Canción añadida en la posición " + posUsuario + ".\nPlaylist: " + numCanciones + "/" + nombres.length
        );

        return numCanciones;
    }

    // Apartado 4: Eliminar una canción
    public static int eliminarCancion(String[] nombres, String[] artistas, double[] duraciones, int numCanciones) {
        if (numCanciones == 0) {
            Interfaz.mostrarError("No hay canciones para eliminar.");
            return numCanciones;
        }

        String tituloVentana = "==== ELIMINAR CANCIÓN ====";
        String listadoActual = generarTextoPlaylist(nombres, artistas, duraciones, numCanciones);

        int posUsuario;
        do {
            posUsuario = Interfaz.pedirEntero(
                tituloVentana,
                listadoActual + "\nIntroduce la posición a eliminar (1 - " + numCanciones + "):"
            );
            if (posUsuario < 1 || posUsuario > numCanciones) {
                Interfaz.mostrarError("Posición incorrecta. Elige entre 1 y " + numCanciones);
            }
        } while (posUsuario < 1 || posUsuario > numCanciones);

        int indiceEliminar = posUsuario - 1;
        String cancionEliminada = "\"" + nombres[indiceEliminar] + "\" de " + artistas[indiceEliminar];

        // Desplazamiento hacia la izquierda
        for (int i = indiceEliminar; i < numCanciones - 1; i++) {
            nombres[i] = nombres[i + 1];
            artistas[i] = artistas[i + 1];
            duraciones[i] = duraciones[i + 1];
        }

        numCanciones--;

        Interfaz.mostrarMensaje(
            tituloVentana,
            "✓ " + cancionEliminada + " eliminada.\nPlaylist: " + numCanciones + "/" + nombres.length
        );

        return numCanciones;
    }

    // Apartado 5: Modificar una canción
    public static void modificarCancion(String[] nombres, String[] artistas, double[] duraciones, int numCanciones) {
        if (numCanciones == 0) {
            Interfaz.mostrarError("No hay canciones para modificar.");
            return;
        }

        String tituloVentana = "==== MODIFICAR CANCIÓN ====";
        String listadoActual = generarTextoPlaylist(nombres, artistas, duraciones, numCanciones);

        int posUsuario;
        do {
            posUsuario = Interfaz.pedirEntero(
                tituloVentana,
                listadoActual + "\nIntroduce la posición a modificar (1 - " + numCanciones + "):"
            );
            if (posUsuario < 1 || posUsuario > numCanciones) {
                Interfaz.mostrarError("Posición incorrecta. Elige entre 1 y " + numCanciones);
            }
        } while (posUsuario < 1 || posUsuario > numCanciones);

        int idx = posUsuario - 1;
        String infoActual = "Canción actual: \"" + nombres[idx] + "\" - " + artistas[idx] + " (" + duraciones[idx] + " min)\n\n";

        String nuevoNombre = Interfaz.pedirTexto(tituloVentana, infoActual + "Nuevo nombre (deja en blanco para mantener):");
        if (!nuevoNombre.isEmpty()) {
            nombres[idx] = nuevoNombre;
        }

        String nuevoArtista = Interfaz.pedirTexto(tituloVentana, infoActual + "Nuevo artista (deja en blanco para mantener):");
        if (!nuevoArtista.isEmpty()) {
            artistas[idx] = nuevoArtista;
        }

        double nuevaDuracion = Interfaz.pedirDouble(tituloVentana, infoActual + "Nueva duración (introduce 0 para mantener):");
        if (nuevaDuracion > 0) {
            duraciones[idx] = nuevaDuracion;
        }

        Interfaz.mostrarMensaje(tituloVentana, "✓ Canción modificada correctamente.");
    }

    // Apartado 6: Buscar canciones de un artista
    public static void buscarPorArtista(String[] nombres, String[] artistas, double[] duraciones, int numCanciones) {
        String tituloVentana = "==== BUSCAR POR ARTISTA ====";
        String artistaBuscado = Interfaz.pedirTexto(tituloVentana, "Introduce el nombre del artista:");

        if (artistaBuscado.isEmpty()) return;

        String resultados = "Canciones de " + artistaBuscado + ":\n\n";
        int contador = 0;

        for (int i = 0; i < numCanciones; i++) {
            if (artistas[i].equalsIgnoreCase(artistaBuscado)) {
                contador++;
                resultados += contador + ". " + nombres[i] + " (" + duraciones[i] + " min)\n";
            }
        }

        if (contador == 0) {
            Interfaz.mostrarMensaje(tituloVentana, "No se encontraron canciones de " + artistaBuscado + " en la playlist.");
        } else {
            Interfaz.mostrarMensaje(tituloVentana, resultados);
        }
    }
}