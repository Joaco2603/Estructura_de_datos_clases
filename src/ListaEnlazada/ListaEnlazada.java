package ListaEnlazada;

public class ListaEnlazada {
    private NodoLista primero;

    public ListaEnlazada() {
        primero = null;
    }

    public boolean estaVacia() {
        return primero == null;
    }

    public NodoLista getPrimero() {
        return primero;
    }

    public void setPrimero(NodoLista primero) {
        this.primero = primero;
    }



    public void insertarAlFinal(String nombre, String tipo, String region, double vida, double ataque, double defensa){
        // Creo la lista
        NodoLista nuevo =  new NodoLista(nombre, tipo, region, vida, ataque, defensa);

        // Valido que la lista no este vacia
        if( estaVacia() ){
            primero = nuevo;
            return;
        }

        // Creo temporal para recorrer
        NodoLista tmp = primero; // Empezamos desde el inicio
        // Consigo el ultimo
        while (tmp.getSiguiente() != null) {
            tmp = tmp.getSiguiente();
        }

        tmp.setSiguiente(nuevo);
    }

    public void insertarAlInicio(String nombre, String tipo, String region, double vida, double ataque, double defensa) {
        NodoLista nuevoNodo = new NodoLista(nombre, tipo, region, vida, ataque, defensa);
        // 2. El siguiente del nuevo nodo debe apuntar a lo que actualmente es el inicio (cabeza)
        nuevoNodo.setSiguiente(primero);
        // 3. Ahora el inicio de la lista pasa a ser nuestro nuevo nodo
        primero = nuevoNodo;
    }

    public NodoLista buscar(String nombre) {
        if (estaVacia()) {
            System.out.println("La lista está vacía.");
            return null;
        }

        NodoLista tmp = primero; // Empezamos desde el inicio
        while (tmp != null) {
            if(tmp.getNombre().equals(nombre)) return tmp;
            tmp = tmp.getSiguiente();
        }
        System.out.println("El nombre buscado no esta en la lista.\n");
        return null;
    }
}
