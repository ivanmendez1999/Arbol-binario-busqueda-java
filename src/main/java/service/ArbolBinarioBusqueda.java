package service;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ArbolBinarioBusqueda {

    private Nodo raiz;

    public ArbolBinarioBusqueda() {
        this.raiz = null;
    }

    public void insercion(Object dato) {
        raiz = insercionRec(raiz, dato);
    }

    private Nodo insercionRec( Nodo actual, Object dato ) {

        if (actual == null) {
            return new Nodo(dato);
        }

        Comparable valor = (Comparable) dato;

        if (valor.compareTo(actual.dato) < 0) {
            actual.izq = insercionRec(actual.izq, dato);
        } else if (valor.compareTo(actual.dato) > 0) {
            actual.der = insercionRec(actual.der, dato);
        }

        return actual;
    }

    public boolean busqueda( Object dato ) {
        return busquedaRec( raiz, dato );
    }

    private boolean busquedaRec(Nodo actual, Object dato) {

        if (actual == null) return false;

        Comparable valor = (Comparable) dato;

        if (valor.compareTo(actual.dato) == 0) return true;

        if (valor.compareTo(actual.dato) < 0) {
            return busquedaRec(actual.izq, dato);
        } else {
            return busquedaRec(actual.der, dato);
        }
    }

    public String recorrido() {
        return recorridoRec(raiz).trim();
    }

    private String recorridoRec(Nodo actual) {

        if (actual == null) return "";

        return recorridoRec(actual.izq)
                + actual.dato + " "
                + recorridoRec(actual.der);
    }

    public void eliminacion(Object dato) {
        raiz = eliminacionRec(raiz, dato);
    }

    private Nodo eliminacionRec(Nodo actual, Object dato) {

        if (actual == null) return null;

        Comparable valor = (Comparable) dato;


        if (valor.compareTo(actual.dato) < 0) {
            actual.izq = eliminacionRec(actual.izq, dato);
        } else if (valor.compareTo(actual.dato) > 0) {
            actual.der = eliminacionRec(actual.der, dato);
        } else {


            if (actual.izq == null && actual.der == null) {
                return null;
            }


            if (actual.izq == null) return actual.der;
            if (actual.der == null) return actual.izq;

            Nodo sucesor = minimo(actual.der);
            actual.dato = sucesor.dato;
            actual.der = eliminacionRec(actual.der, sucesor.dato);
        }

        return actual;
    }

    private Nodo minimo( Nodo actual ) {
        while (actual.izq != null) {
            actual = actual.izq;
        }
        return actual;
    }
}
