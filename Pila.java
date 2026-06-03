/*
 * Implementación de Pila basada en Nodos
 * Creado para cumplir requisitos de Actividad 2
 */
public class Pila {
    private int cuenta;
    private Nodo cima; // El elemento más reciente (top)

    public Pila() {
        this.cuenta = 0;
        this.cima = null;
    }

    public boolean esVacia() {
        return cuenta == 0;
    }

    public int tamanio() {
        return cuenta;
    }

    // Apilar (agregar en la cima)
    public void apilar(Object dato) {
        if (dato == null) return;
        Nodo nuevo = new Nodo(dato);
        if (esVacia()) {
            cima = nuevo;
        } else {
            nuevo.setDerecha(cima);
            cima.setIzquierda(nuevo);
            cima = nuevo;
        }
        cuenta++;
    }

    // Desapilar (sacar de la cima)
    public Object desapilar() {
        if (esVacia()) {
            return null;
        }
        Object datoExtraido = cima.getDato();
        cima = cima.getDerecha();
        if (cima != null) {
            cima.setIzquierda(null);
        }
        cuenta--;
        return datoExtraido;
    }

    public Object peek() {
        if (esVacia()) return null;
        return cima.getDato();
    }

    public boolean contiene(Object dato) {
        return buscar(dato) != null;
    }

    public Object buscar(Object dato) {
        Nodo actual = cima;
        while (actual != null) {
            if (actual.getDato().equals(dato)) {
                return actual.getDato();
            }
            actual = actual.getDerecha();
        }
        return null;
    }

    public void limpiar() {
        cima = null;
        cuenta = 0;
    }

    public void mostrar() {
        if (esVacia()) {
            System.out.println("La pila está vacía.");
            return;
        }
        Nodo actual = cima;
        while (actual != null) {
            System.out.println(actual.getDato().toString());
            actual = actual.getDerecha();
        }
    }
}