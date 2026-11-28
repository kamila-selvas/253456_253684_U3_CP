import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;


public class ArbolBinario {
    private NodoIndice raiz;

    public NodoIndice getRaiz() { return raiz; }
    public boolean estaVacio() { return raiz == null; }

    /** Define la raíz **/
    public NodoIndice insertarRaiz(String titulo, int pagina) {
        raiz = new NodoIndice(titulo, pagina);
        return raiz;
    }

    /** Agrega un hijo al final de la lista de hijos del padre. */
    public NodoIndice agregarHijo(NodoIndice padre, String titulo, int pagina) {
        NodoIndice nuevo = new NodoIndice(titulo, pagina);
        if (padre.getIzquierdo() == null) {
            padre.setIzquierdo(nuevo);
        } else {
            NodoIndice actual = padre.getIzquierdo();
            while (actual.getDerecho() != null) {
                actual = actual.getDerecho();
            }
            actual.setDerecho(nuevo);
        }
        return nuevo;
    }

    /** Busca un nodo por título*/
    public NodoIndice buscar(String titulo) {
        return buscar(raiz, titulo);
    }

    private NodoIndice buscar(NodoIndice nodo, String titulo) {
        if (nodo == null) return null;
        if (nodo.getTitulo().equalsIgnoreCase(titulo)) return nodo;
        NodoIndice enHijos = buscar(nodo.getIzquierdo(), titulo);
        if (enHijos != null) return enHijos;
        return buscar(nodo.getDerecho(), titulo);
    }

    /** Recorrido en preorden: raíz, hijos, hermanos*/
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

    /** Recorrido por niveles: todos los temas antes de sus subtemas. */
    public List<NodoIndice> porNiveles() {
        List<NodoIndice> res = new ArrayList<>();
        if (raiz == null) return res;
        Queue<NodoIndice> cola = new LinkedList<>();
        cola.add(raiz);
        while (!cola.isEmpty()) {
            NodoIndice n = cola.poll();
            res.add(n);
            // todos los hijos de n: primer hijo y sus hermanos
            for (NodoIndice h = n.getIzquierdo(); h != null; h = h.getDerecho()) {
                cola.add(h);
            }
        }
        return res;
    }

    /** Niveles de un nodo: 0 = unidad, 1 = tema, 2 = subtema. */
    public int nivelDe(NodoIndice objetivo) {
        return nivelDe(raiz, objetivo, 0);
    }

    private int nivelDe(NodoIndice nodo, NodoIndice objetivo, int nivel) {
        if (nodo == null) return -1;
        if (nodo == objetivo) return nivel;
        int r = nivelDe(nodo.getIzquierdo(), objetivo, nivel + 1);
        if (r != -1) return r;
        return nivelDe(nodo.getDerecho(), objetivo, nivel);
    }

    /** Cuenta nodos que están a la profundidad indicada. */
    public int contarPorNivel(int nivelBuscado) {
        int total = 0;
        for (NodoIndice n : preorden()) {
            if (nivelDe(n) == nivelBuscado) total++;
        }
        return total;
    }
}
