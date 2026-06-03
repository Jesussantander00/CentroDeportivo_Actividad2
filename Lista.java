/*
 * Basado en el código base de: John Carlos Arrieta Arrieta
 * Completado con los métodos requeridos para el Caso 24
 */
public class Lista {
    private int cuenta;
    private Nodo primero;
    private Nodo ultimo;

    public Lista() {
        this.cuenta = 0;
        this.primero = null;
        this.ultimo = null;
    }

    public boolean esVacia() {
        return cuenta == 0;
    }

    public int cuentaElementos() {
        return cuenta;
    }

    public void agregar(Object dato) {
        try {
            if (dato == null) {
                throw new Exception("El dato no puede ser nulo");
            }
            Nodo objetivo = new Nodo(dato);
            if (esVacia()) {
                objetivo.setIzquierda(null);
                objetivo.setDerecha(null);
                primero = objetivo;
                ultimo = objetivo;
            } else {
                ultimo.setDerecha(objetivo);
                objetivo.setIzquierda(ultimo);
                objetivo.setDerecha(null);
                ultimo = objetivo;
            }
            cuenta++;
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void agregarAlInicio(Object dato) {
        Nodo nuevo = new Nodo(dato);
        if (esVacia()) {
            primero = nuevo;
            ultimo = nuevo;
        } else {
            nuevo.setDerecha(primero);
            primero.setIzquierda(nuevo);
            primero = nuevo;
        }
        cuenta++;
    }

    public void agregarEnPosicion(int indice, Object dato) {
        if (indice < 0 || indice > cuenta) return;
        if (indice == 0) {
            agregarAlInicio(dato);
            return;
        }
        if (indice == cuenta) {
            agregar(dato);
            return;
        }
        Nodo nuevo = new Nodo(dato);
        Nodo actual = primero;
        for (int i = 0; i < indice; i++) {
            actual = actual.getDerecha();
        }
        Nodo anterior = actual.getIzquierda();
        anterior.setDerecha(nuevo);
        nuevo.setIzquierda(anterior);
        nuevo.setDerecha(actual);
        actual.setIzquierda(nuevo);
        cuenta++;
    }

    public void eliminarPrimero() {
        if (!esVacia()) {
            if (cuenta == 1) {
                limpiar();
            } else {
                primero = primero.getDerecha();
                primero.setIzquierda(null);
                cuenta--;
            }
        }
    }

    public void eliminarUltimo() {
        if (!esVacia()) {
            if (cuenta == 1) {
                limpiar();
            } else {
                ultimo = ultimo.getIzquierda();
                ultimo.setDerecha(null);
                cuenta--;
            }
        }
    }

    public void eliminarEnPosicion(int indice) {
        if (indice < 0 || indice >= cuenta || esVacia()) return;
        if (indice == 0) {
            eliminarPrimero();
            return;
        }
        if (indice == cuenta - 1) {
            eliminarUltimo();
            return;
        }
        Nodo actual = primero;
        for (int i = 0; i < indice; i++) {
            actual = actual.getDerecha();
        }
        Nodo anterior = actual.getIzquierda();
        Nodo siguiente = actual.getDerecha();
        anterior.setDerecha(siguiente);
        siguiente.setIzquierda(anterior);
        cuenta--;
    }

    public Object buscarDato(int indice) {
        if (indice < 0 || indice >= cuenta || esVacia()) return null;
        Nodo actual = primero;
        for (int i = 0; i < indice; i++) {
            actual = actual.getDerecha();
        }
        return actual.getDato();
    }

    public Object buscarDato(Object dato) {
        Nodo actual = primero;
        while (actual != null) {
            if (actual.getDato().equals(dato)) {
                return actual.getDato();
            }
            actual = actual.getDerecha();
        }
        return null;
    }

    public boolean contiene(Object dato) {
        return buscarDato(dato) != null;
    }

    public void limpiar() {
        primero = null;
        ultimo = null;
        cuenta = 0;
    }

    public void mostrarAdelante() {
        if (esVacia()) {
            System.out.println("La lista está vacía.");
            return;
        }
        Nodo actual = primero;
        while (actual != null) {
            System.out.println(actual.getDato().toString());
            actual = actual.getDerecha();
        }
    }

    public void mostrarAtras() {
        if (esVacia()) {
            System.out.println("La lista está vacía.");
            return;
        }
        Nodo actual = ultimo;
        while (actual != null) {
            System.out.println(actual.getDato().toString());
            actual = actual.getIzquierda();
        }
    }
}