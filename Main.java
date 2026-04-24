package listaEnlazada;

public class Main {
    public static void main(String[] args) {

        // Crea un Main que simule el historial de canciones de Spotify Yopal: agrega 5
        // canciones, elimina la primera reproducida, busca una canción específica y
        // muestra la lista.

        ListaEnlazada historial = new ListaEnlazada();
        historial.insertarAlFinal("Yo perro sola");
        historial.insertarAlFinal("Ayer y hoy");
        historial.insertarAlFinal("Perdoname la vida");
        historial.insertarAlFinal("Eoo");
        historial.insertarAlFinal("Velda");

        System.out.println("-------------------------------------");
        System.out.println("Mostramos la lista de canciones");
        historial.mostrar();
        System.out.println("-------------------------------------");
        System.out.println("Eliminamos la primera primera reproducida");
        historial.eliminarAlInicio();
        historial.mostrar();
        System.out.println("-------------------------------------");
        System.out.println("Buscamos una canción en especifico (en este caso Eoo)");
        System.out.println(historial.buscar("Eoo"));
        historial.mostrar();




    }
}