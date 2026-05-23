package main;
import modelo.PartidoPadel;
import persistencia.GestorPadelBinario;
import persistencia.GestorPadelTexto;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Crear lista de partidos
        List<PartidoPadel> partidos = new ArrayList<>();
        partidos.add(new PartidoPadel("Rodin/Javier", "Luis/Mateo", "6-4 6-3"));
        partidos.add(new PartidoPadel("Emily/Daniela", "Luciana/Julia", "7-5 6-7 6-2"));
        partidos.add(new PartidoPadel("Anahi/Maribel", "Maritza/Yesly", "6-0 6-1"));

        GestorPadelBinario gestorBinario = new GestorPadelBinario();
        GestorPadelTexto gestorTexto = new GestorPadelTexto();

        // Rutas de archivos
        String archivoBinario = "partidos.dat";
        String archivoTexto = "partidos.txt";

        // GUARDAR DATOS
        gestorBinario.guardarPartidos(archivoBinario, partidos);

        gestorTexto.guardarPartidos(archivoTexto, partidos);

        // RECUPERAR DATOS
        List<PartidoPadel> partidosBinario = gestorBinario.cargarPartidos(archivoBinario);
        List<PartidoPadel> partidosTexto = gestorTexto.leerPartidos(archivoTexto);

        // MOSTRAR RESULTADOS
        System.out.println("\n=== DATOS DESDE ARCHIVO BINARIO ===");
        for (int i = 0; i < partidosBinario.size(); i++) {
            System.out.println(partidosBinario.get(i));
        }

        System.out.println("\n=== DATOS DESDE ARCHIVO TEXTO ===");
        for (int i = 0; i < partidosTexto.size(); i++) {
            System.out.println(partidosTexto.get(i));
        }
    }
}
