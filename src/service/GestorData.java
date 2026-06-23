package service;

import model.Conductor;
import model.Vehiculo;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class GestorData {
    private ArrayList<Vehiculo> flota = new ArrayList<>();

    public ArrayList<Vehiculo> importarFlota(String rutaArchivo) {
        // lee archivo .txt de /resources línea por línea

        // controla excepción de error en el archivo
        try {
            File archivo = new File(rutaArchivo);
            Scanner lector = new Scanner(archivo);

            // bucle de lectura
            while (lector.hasNextLine()) {
                String fila = lector.nextLine();

                // separación de datos por delimitador ';'
                String[] delimitado = fila.split(";");
                if (delimitado.length == 6) {
                    Conductor conductor  = new Conductor();
                    conductor.setNombre(delimitado[0].trim());
                    conductor.setRut(delimitado[1].trim());
                    conductor.setHorasTrabajo(Integer.parseInt(delimitado[2].trim()));
                    Vehiculo vehiculo = new Vehiculo();
                    vehiculo.setMarca(delimitado[3].trim());
                    vehiculo.setModelo(delimitado[4].trim());
                    vehiculo.setColor(delimitado[5].trim());
                    vehiculo.setConductor(conductor);
                    // agrega a lista flota
                    flota.add(vehiculo);

                }
            }
            // liberación recursos
            lector.close();
        } catch (Exception error) {
            System.out.println("Error en la lectura del archivo: " + error.getMessage());
        }
        return flota;
    }

    public void mostrarFlota() {
        flota.forEach(System.out::println);
    }

    public void buscarPorMarca(String marca) {
        System.out.println("--- Resultados búsqueda marca:  " + marca + " ----");
        for (Vehiculo v : flota) {
            if (v.getMarca().equalsIgnoreCase((marca))) {
                System.out.println(v);
            }
        }

    }
}
