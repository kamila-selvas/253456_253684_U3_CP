import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * Árbol binario estricto: cada nodo tiene máximo 2 hijos (izquierdo y derecho).
 * Raíz = unidad, hijos de la unidad = temas, hijos de un tema = subtemas.
 */
public class ArbolBinario {
    private NodoIndice raiz;

    public NodoIndice getRaiz() { return raiz; }
    public boolean estaVacio() { return raiz == null; }

    /** Define la raíz. */
    public NodoIndice insertarRaiz(String titulo, int pagina) {
        raiz = new NodoIndice(titulo, pagina);
        return raiz;
    }

    /** Agrega un hijo al padre: primero a la izquierda y luego a la derecha.
     *  Si el padre ya tiene sus 2 hijos, devuelve null. */
    public NodoIndice agregarHijo(NodoIndice padre, String titulo, int pagina) {
        NodoIndice nuevo = new NodoIndice(titulo, pagina);
        if (padre.getIzquierdo() == null) {
            padre.setIzquierdo(nuevo);
        } else if (padre.getDerecho() == null) {
            padre.setDerecho(nuevo);
        } else {
            return null;
        }
        return nuevo;
    }

    /** Busca un nodo por título. */
    public NodoIndice buscar(String titulo) {
        return buscar(raiz, titulo);
    }

    private NodoIndice buscar(NodoIndice nodo, String titulo) {
        if (nodo == null) return null;
        if (nodo.getTitulo().equalsIgnoreCase(titulo)) return nodo;
        NodoIndice enIzquierdo = buscar(nodo.getIzquierdo(), titulo);
        if (enIzquierdo != null) return enIzquierdo;
        return buscar(nodo.getDerecho(), titulo);
    }

    /** Recorrido en preorden: raíz, subárbol izquierdo, subárbol derecho. */
    public List<NodoIndice> preorden() {
        List<NodoIndice> res = new ArrayList<>();
        preorden(raiz, res);
        return res;
    }

    private void preorden(NodoIndice nodo, List<NodoIndice> res) {
        if (nodo == null) return;
        res.add(nodo);
        preorden(nodo.getIzquierdo(), res);
        preorden(nodo.getDerecho(), res);
    }

    /** Recorrido por niveles (con cola): todos los temas antes de sus subtemas. */
    public List<NodoIndice> porNiveles() {
        List<NodoIndice> res = new ArrayList<>();
        if (raiz == null) return res;
        Queue<NodoIndice> cola = new LinkedList<>();
        cola.add(raiz);
        while (!cola.isEmpty()) {
            NodoIndice n = cola.poll();
            res.add(n);
            if (n.getIzquierdo() != null) cola.add(n.getIzquierdo());
            if (n.getDerecho() != null) cola.add(n.getDerecho());
        }
        return res;
    }

    /** Nivel de un nodo: 0 = unidad, 1 = tema, 2 = subtema. */
    public int nivelDe(NodoIndice objetivo) {
        return nivelDe(raiz, objetivo, 0);
    }

    private int nivelDe(NodoIndice nodo, NodoIndice objetivo, int nivel) {
        if (nodo == null) return -1;
        if (nodo == objetivo) return nivel;
        int r = nivelDe(nodo.getIzquierdo(), objetivo, nivel + 1);
        if (r != -1) return r;
        return nivelDe(nodo.getDerecho(), objetivo, nivel + 1);
    }

    /** Cuenta los nodos que están a la profundidad indicada. */
    public int contarPorNivel(int nivelBuscado) {
        int total = 0;
        for (NodoIndice n : preorden()) {
            if (nivelDe(n) == nivelBuscado) total++;
        }
        return total;
    }
}
