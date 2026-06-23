package app;

import service.GestorData;

public class Main {
    public static void main(String[] args) {
        GestorData gestor = new GestorData();

        System.out.println("---- Sistema Revisión Flota ----");

        // 1. Carga datos desde .txt
        gestor.importarFlota("flota.txt");

        // 2. Mostrar por consola
        System.out.println("Listado completo de flota disponible");
        gestor.mostrarFlota();

        // 3. Filtros de búsqueda (marca)
        gestor.buscarPorMarca("Hyundai");

    }
}
