package listaEnlazada;

public class ListaEnlazada {

    private Nodo cabeza; // primer vagón o primera posicion
    private int tamanio;

    public ListaEnlazada() {
        this.cabeza = null;
        this.tamanio = 0;
    }

    // insertar al inicio - 0(1)

    public void insertarAlInicio(String dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
        tamanio++;
    }

    // insertar al final

    public void insertarAlFinal(String dato) {
        Nodo nuevo = new Nodo(dato);

        if (cabeza == null) {
            cabeza = nuevo;
            tamanio++;
            return;
        }

        Nodo actual = cabeza;
        while (actual.siguiente != null)
            actual = actual.siguiente;
        actual.siguiente = nuevo;
        tamanio++; // Estudiar este punto

    }

    // eliminar al inicio
    public String eliminarAlInicio() {
        if (cabeza == null) {
            return null;
        }
        String dato = cabeza.dato;
        cabeza = cabeza.siguiente;
        tamanio--;
        return dato;
    }

    // Buscar un elemento

    public boolean buscar(String dato) {
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.dato.equals(dato))
                return true;
            actual = actual.siguiente;
        }
        return false;
    }

    // Mostar todos los elemntos

    public void mostrar() {
        Nodo actual = cabeza;
        while (actual != null) {
            System.out.println(actual.dato + "->");
            actual = actual.siguiente;
        }
        System.out.println("null");
    }

    // Implementa el método 'tamanio()' que retorne cuántos elementos tiene la
    // lista.

    public int tamanio(){
        return tamanio;
    }     

    //  Crea 'obtenerPorIndice(int i)' que retorne el elemento en la posición i.

    public int obtenerPorIndice(int i){
        if(i < 0 || i >= tamanio){
            throw new IndexOutOfBoundsException("Índice fuera de rango");
        }
        Nodo actual = cabeza;
        for(int j = 0; j < i; j++){
            actual = actual.siguiente;
        }
        return Integer.parseInt(actual.dato);
    }

    //  Implementa 'eliminarPorValor(String dato)' que elimine el primer nodo que contenga ese valor.

    public void eliminarPorValor(String dato){
        if(cabeza == null){
            return; // Lista vacía, no hay nada que eliminar
        }
        if(cabeza.dato.equals(dato)){
            cabeza = cabeza.siguiente; // Eliminar el nodo cabeza
            tamanio--;
            return;
        }
        Nodo actual = cabeza;
        while(actual.siguiente != null){
            if(actual.siguiente.dato.equals(dato)){
                actual.siguiente = actual.siguiente.siguiente; // Eliminar el nodo encontrado
                tamanio--;
                return;
            }
            actual = actual.siguiente;
        }
    }

    // Agrega 'invertir()' que invierta el orden de la lista (sin usar estructuras auxiliares).
    public void invertir(){
        Nodo anterior = null;
        Nodo actual = cabeza;
        Nodo siguiente = null;

        while(actual != null){
            siguiente = actual.siguiente; // Guardar el siguiente nodo
            actual.siguiente = anterior; // Invertir el enlace
            anterior = actual; // Mover el nodo anterior hacia adelante
            actual = siguiente; // Mover el nodo actual hacia adelante
        }
        cabeza = anterior; // Actualizar la cabeza de la lista
    }

    //RETO: Implementa 'detectarCiclo()' que retorne true si la lista tiene un ciclo(usa el algoritmo de la tortuga y la liebre – Floyd).
    public boolean detectarCiclo(){
        Nodo tortuga = cabeza;
        Nodo liebre = cabeza;

        while(liebre != null && liebre.siguiente != null){
            tortuga = tortuga.siguiente; // Mover la tortuga 1 paso
            liebre = liebre.siguiente.siguiente; // Mover la liebre 2 pasos

            if(tortuga == liebre){
                return true; // Se ha detectado un ciclo
            }
        }
        return false; // No se ha detectado ningún ciclo
    }

}
