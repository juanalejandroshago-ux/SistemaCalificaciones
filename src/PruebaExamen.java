/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author juana
 */
public class PruebaExamen {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        listaDoble calificaciones = new listaDoble();

        calificaciones.insertarOrdenado(8.5);
        calificaciones.insertarOrdenado(6.0);
        calificaciones.insertarOrdenado(10.0);
        calificaciones.insertarOrdenado(7.5);
        calificaciones.insertarOrdenado(3.0);

        System.out.println("Lista ordenada: " + calificaciones.toString());

        System.out.println("Total entregados: " + calificaciones.getTamanio());

        calificaciones.eliminarCalificacion(3.0);
        System.out.println("Sin invalida (3.0): " + calificaciones.toString());

        calificaciones.actualizar(9.0, 1);
        System.out.println("Tras corregir: " + calificaciones.toString());

        System.out.println("Minima: " + calificaciones.obtenerMinima());
        System.out.println("Maxima: " + calificaciones.obtenerMaxima());
        System.out.println("Mediana: " + calificaciones.obtenerMediana());
        System.out.println("Posicion 2: " + calificaciones.obtenerCalificacion(2));

        System.out.println("Buscar 10.0: " + calificaciones.Buscar(10.0));
        System.out.println("Buscar 5.0: " + calificaciones.Buscar(5.0));
    }
    
}
