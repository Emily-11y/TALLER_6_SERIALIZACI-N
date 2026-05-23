package persistencia;

import modelo.PartidoPadel;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestorPadelTexto {//Guarda los partidos en un archivo de texto.

    public void guardarPartidos(String rutaArchivo, List<PartidoPadel> partidos) {
        //try-with-resources
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaArchivo))) {
            for (int i = 0; i < partidos.size(); i++) {
                String linea = partidos.get(i).getPareja1() + ";" + partidos.get(i).getPareja2() + ";"
                        + partidos.get(i).getMarcadorFinal();

                bw.write(linea);
                bw.newLine();
            }
            System.out.println("Partidos guardados correctamente en archivo de texto.");

        } catch (IOException e) {
            System.out.println("Error al guardar archivo de texto");
            e.printStackTrace();
        }
    }

    //lectura
    public List<PartidoPadel> leerPartidos(String rutaArchivo) {

        List<PartidoPadel> partidos = new ArrayList<>();
        
        try (BufferedReader leer = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = leer.readLine()) != null) {
                String[] datos = linea.split(";");// Separar usando ;

                if (datos.length == 3) {// Validar longitud
                    PartidoPadel partido = new PartidoPadel(datos[0], datos[1], datos[2]);
                    partidos.add(partido);
                }
            }

            System.out.println("Partidos leídos correctamente desde archivo de texto.");

        } catch (IOException e) {
            System.out.println("Error al leer archivo de texto:");
            e.printStackTrace();
        }

        return partidos;
    }
}
