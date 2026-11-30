/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author juana
 */
public class listaDoble {
    private int tamanio;
    private nodo cabeza;
    private nodo cola;

    public listaDoble() {
        tamanio = 0;
        cabeza = null;
        cola = null;
    }

    public boolean estaVacia() {
        if (cabeza == null && cola == null) {
            return true;
        } else {
            return false;
        }
    }
    public int getTamanio() {
        return tamanio;
    }

    public boolean Buscar(double x) {
        if (estaVacia()) {
            return false;
        }
        nodo aux = cabeza;
        while (aux != null) {
            if (aux.getDato() == x) {
                return true;
            }
            aux = aux.getSig();
        }
        return false;
    }

    public nodo obtenerNodo(int pos) {
        if (pos <= 0 || pos > tamanio) {
            throw new IllegalStateException("Posicion invalida : " + pos + " Rango valido es de 1 a " + tamanio);
        }
        nodo aux = cabeza;
        for (int i = 1; i < pos; i++) {
            aux = aux.getSig();
        }
        return aux;
    }

    public double obtenerCalificacion(int pos) {
        return obtenerNodo(pos).getDato();
    }

    public double obtenerMinima() {
        if (estaVacia()) {
            throw new IllegalStateException("La lista esta vacia");
        }
        return cabeza.getDato();
    }

    public double obtenerMaxima() {
        if (estaVacia()) {
            throw new IllegalStateException("La lista esta vacia");
        }
        return cola.getDato();
    }

    public double obtenerMediana() {
        if (estaVacia()) {
            throw new IllegalStateException("La lista esta vacia");
        }
        if (tamanio % 2 == 1) {
            int mitad = (tamanio / 2) + 1;
            return obtenerNodo(mitad).getDato();
        } else {
            int pos1 = tamanio / 2;
            int pos2 = pos1 + 1;
            double v1 = obtenerNodo(pos1).getDato();
            double v2 = obtenerNodo(pos2).getDato();
            return (v1 + v2) / 2.0;
        }
    }

    public void insertarAlInicio(double dato) {
        nodo nuevo = new nodo(dato);
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
            tamanio++;
        } else {
            nuevo.setSig(cabeza);
            cabeza.setAnt(nuevo);
            cabeza = nuevo;
            tamanio++;
        }
    }

    public void insertarFinal(double dato) {
        nodo nuevo = new nodo(dato);
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
            tamanio++;
        } else {
            cola.setSig(nuevo);
            nuevo.setAnt(cola);
            cola = nuevo;
            tamanio++;
        }
    }

    public void insertarOrdenado(double dato) {
        if (estaVacia() || dato <= cabeza.getDato()) {
            insertarAlInicio(dato);
        } else if (dato >= cola.getDato()) {
            insertarFinal(dato);
        } else {
            nodo nuevo = new nodo(dato);
            nodo aux = cabeza;
            while (aux != null && aux.getDato() < dato) {
                aux = aux.getSig();
            }
            nodo anterior = aux.getAnt();
            nuevo.setSig(aux);
            nuevo.setAnt(anterior);
            anterior.setSig(nuevo);
            aux.setAnt(nuevo);
            tamanio++;
        }
    }

    public double eliminarAlInicio() {
        if (estaVacia()) {
            throw new IllegalStateException("La lista esta vacia");
        }
        double dato = cabeza.getDato();
        if (cabeza == cola) {
            cabeza = null;
            cola = null;
        } else {
            cabeza = cabeza.getSig();
            cabeza.getAnt().setSig(null);
            cabeza.setAnt(null);
        }
        tamanio--;
        return dato;
    }

    public double eliminarAlFinal() {
        if (estaVacia()) {
            throw new IllegalStateException("La lista esta vacia");
        }
        double dato = cola.getDato();
        if (cabeza == cola) {
            cabeza = null;
            cola = null;
        } else {
            cola = cola.getAnt();
            cola.getSig().setAnt(null);
            cola.setSig(null);
        }
        tamanio--;
        return dato;
    }

    public double eliminarPorPosicion(int pos) {
        if (pos <= 0 || pos > tamanio) {
            throw new IllegalStateException("Posicion invalida : " + pos + " Rango valido es de 1 a " + tamanio);
        }
        if (pos == 1) {
            return eliminarAlInicio();
        }
        if (pos == tamanio) {
            return eliminarAlFinal();
        }
        nodo aux = obtenerNodo(pos);
        double dato = aux.getDato();
        aux.getAnt().setSig(aux.getSig());
        aux.getSig().setAnt(aux.getAnt());
        aux.setSig(null);
        aux.setAnt(null);
        tamanio--;
        return dato;
    }

    public boolean eliminarCalificacion(double dato) {
        if (estaVacia()) {
            return false;
        }
        nodo aux = cabeza;
        int pos = 1;
        while (aux != null) {
            if (aux.getDato() == dato) {
                eliminarPorPosicion(pos);
                return true;
            }
            aux = aux.getSig();
            pos++;
        }
        return false;
    }

    public void actualizar(double nuevoDato, int pos) {
        eliminarPorPosicion(pos);
        insertarOrdenado(nuevoDato);
    }

    public String toString() {
        String res = "null -";
        nodo aux = cabeza;
        while (aux != null) {
            res = res + "-[" + aux.getDato() + "]-";
            aux = aux.getSig();
        }
        res = res + "null";
        return res;
    }
    
    
}
    

