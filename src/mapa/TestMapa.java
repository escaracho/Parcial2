package mapa;

import List.List;
import priorityQueue.PriorityQueue;
import priorityQueue.Entry;

/**
 * Clase de prueba para demostrar el funcionamiento del TDA Mapa
 */
public class TestMapa {

    public static void main(String[] args) {
        System.out.println("===============================================");
        System.out.println("     PRUEBA DEL TDA MAPA DE CIUDADES");
        System.out.println("===============================================\n");

        // Crear un mapa de ciudades (usando String para representar ciudades)
        Mapa<String> mapa = new Mapa<String>();

        System.out.println("1. AGREGANDO CIUDADES AL MAPA");
        System.out.println("-------------------------------");
        mapa.agregarCiudad("Buenos Aires");
        mapa.agregarCiudad("Córdoba");
        mapa.agregarCiudad("Rosario");
        mapa.agregarCiudad("Mendoza");
        mapa.agregarCiudad("La Plata");
        mapa.agregarCiudad("Mar del Plata");
        System.out.println("Ciudades agregadas: Buenos Aires, Córdoba, Rosario, Mendoza, La Plata, Mar del Plata\n");

        System.out.println("2. CONECTANDO CIUDADES CON RUTAS");
        System.out.println("----------------------------------");
        mapa.conectar("Buenos Aires", "La Plata", 56);
        mapa.conectar("Buenos Aires", "Rosario", 300);
        mapa.conectar("Buenos Aires", "Mar del Plata", 400);
        mapa.conectar("Córdoba", "Rosario", 400);
        mapa.conectar("Córdoba", "Mendoza", 600);
        mapa.conectar("Buenos Aires", "Córdoba", 700);
        mapa.conectar("Rosario", "Mendoza", 650);
        mapa.conectar("La Plata", "Mar del Plata", 350);
        System.out.println("Rutas creadas (bidireccionales)\n");

        System.out.println("3. MOSTRANDO MAPA COMPLETO");
        System.out.println("---------------------------");
        mapa.mostrarMapa();

        System.out.println("\n4. PROBANDO MÉTODO conectadas()");
        System.out.println("--------------------------------");
        pruebaConectadas(mapa, "Buenos Aires");
        pruebaConectadas(mapa, "Córdoba");
        pruebaConectadas(mapa, "Rosario");

        System.out.println("\n5. PROBANDO MÉTODO masCercanas()");
        System.out.println("----------------------------------");
        Par<String> masCercanas = mapa.masCercanas();
        if (masCercanas != null) {
            System.out.println("Par de ciudades más cercanas: " + masCercanas);
        } else {
            System.out.println("No hay ciudades conectadas");
        }

        System.out.println("\n6. PROBANDO MÉTODO conectadasPor()");
        System.out.println("------------------------------------");
        pruebaConectadasPor(mapa, 400);
        System.out.println();
        pruebaConectadasPor(mapa, 600);

        System.out.println("\n7. ELIMINANDO UNA CIUDAD");
        System.out.println("-------------------------");
        System.out.println("Eliminando la ciudad: Rosario");
        mapa.eliminarCiudad("Rosario");
        System.out.println("\nMapa después de eliminar Rosario:");
        mapa.mostrarMapa();

        System.out.println("\n8. CIUDADES MÁS CERCANAS DESPUÉS DE ELIMINAR");
        System.out.println("----------------------------------------------");
        masCercanas = mapa.masCercanas();
        if (masCercanas != null) {
            System.out.println("Par de ciudades más cercanas: " + masCercanas);
        }

        System.out.println("\n===============================================");
        System.out.println("        PRUEBAS COMPLETADAS CON ÉXITO");
        System.out.println("===============================================");
    }

    /**
     * Método auxiliar para probar el método conectadas()
     */
    private static void pruebaConectadas(Mapa<String> mapa, String ciudad) {
        System.out.println("\nCiudades conectadas directamente desde " + ciudad + ":");
        List<String> conectadas = mapa.conectadas(ciudad);

        if (conectadas.getSize() == 0) {
            System.out.println("  No hay ciudades conectadas");
        } else {
            conectadas.First();
            while (!conectadas.atEnd()) {
                try {
                    String ciudadConectada = conectadas.getCurrent();
                    System.out.println("  - " + ciudadConectada);
                    conectadas.advance();
                } catch (Exception e) {
                    break;
                }
            }
        }
    }

    /**
     * Método auxiliar para probar el método conectadasPor()
     */
    private static void pruebaConectadasPor(Mapa<String> mapa, int distanciaMaxima) {
        System.out.println("\nCiudades conectadas con distancia <= " + distanciaMaxima + " km:");
        PriorityQueue<Integer, Par<String>> cola = mapa.conectadasPor(distanciaMaxima);

        if (cola.isEmpty()) {
            System.out.println("  No hay ciudades conectadas con esa distancia");
        } else {
            int contador = 0;
            while (!cola.isEmpty()) {
                Entry<Integer, Par<String>> entrada = cola.removeMin();
                contador++;
                System.out.println("  " + contador + ". " + entrada.getValue() +
                                   " [Prioridad: " + entrada.getKey() + " km]");
            }
        }
    }
}
