package persistencia;
import modelo.PartidoPadel;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestorPadelBinario {// Guarda una lista de partidos en un archivo binario.
    
    public void guardarPartidos(String rutaArchivo, List<PartidoPadel> partidos) {
        //EN ESTE PROGRAMA HAGO USO DE : try-with-resources
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(rutaArchivo))) {
            oos.writeObject(partidos);
            System.out.println("Partidos guardados correctamente en archivo binario.");

        } catch (IOException e) {
            System.out.println("Error al guardar archivo binario:");
            e.printStackTrace();
        }
    }

    /**
     * Carga los partidos desde un archivo binario.
     */
    @SuppressWarnings("unchecked")
    public List<PartidoPadel> cargarPartidos(String rutaArchivo) {
        List<PartidoPadel> partidos = new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(rutaArchivo))) {

            partidos = (List<PartidoPadel>) ois.readObject();

            System.out.println("Partidos cargados correctamente desde archivo binario.");

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al cargar archivo binario:");
            e.printStackTrace();
        }

        return partidos;
    }
}
