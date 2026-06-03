/*
 * Basado en el código base de: John Carlos Arrieta Arrieta
 * Completado con los métodos requeridos para el Caso 24
 */
public class Cola {
    private int cuenta;
    private Nodo frente; // primer elemento (head)
    private Nodo fin;    // último elemento (tail)

    public Cola() {
        this.cuenta = 0;
        this.frente = null;
        this.fin = null;
    }

    public boolean esVacia() {
        return cuenta == 0;
    }

    public int tamanio() {
        return cuenta;
    }

    // Encolar (agregar al final)
    public void encolar(Object dato) {
        try {
            if (dato == null) {
                throw new Exception("El dato no puede ser nulo");
            }
            Nodo nuevo = new Nodo(dato);
            if (esVacia()) {
                frente = nuevo;
                fin = nuevo;
            } else {
                fin.setDerecha(nuevo);
                nuevo.setIzquierda(fin);
                fin = nuevo;
            }
            cuenta++;
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // Desencolar (sacar del frente)
    public Object desencolar() {
        if (esVacia()) {
            return null;
        }
        Object datoExtraido = frente.getDato();
        if (cuenta == 1) {
            limpiar();
        } else {
            frente = frente.getDerecha();
            frente.setIzquierda(null);
            cuenta--;
        }
        return datoExtraido;
    }

    public Object peek() {
        if (esVacia()) return null;
        return frente.getDato();
    }

    public boolean contiene(Object dato) {
        Nodo actual = frente;
        while (actual != null) {
            if (actual.getDato().equals(dato)) {
                return true;
            }
            actual = actual.getDerecha();
        }
        return false;
    }

    public void limpiar() {
        frente = null;
        fin = null;
        cuenta = 0;
    }

    public void mostrar() {
        if (esVacia()) {
            System.out.println("La cola está vacía.");
            return;
        }
        Nodo actual = frente;
        while (actual != null) {
            System.out.println(actual.getDato().toString());
            actual = actual.getDerecha();
        }
    }
}