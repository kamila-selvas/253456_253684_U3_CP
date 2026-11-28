
public class IndiceLibro {
    private static final int NIVEL_TEMA = 1;
    private static final int NIVEL_SUBTEMA = 2;

    private final ArbolBinario arbol = new ArbolBinario();

    /** Funcionalidad 1: almacenar la unidad (raíz) con su página. */
    public boolean registrarUnidad(String nombre, int pagina) {
        if (!datosValidos(nombre, pagina)) return false;
        arbol.insertarRaiz(nombre, pagina);
        return true;
    }

    /** sirve para almacenar un tema bajo la unidad. */
    public boolean registrarTema(String nombre, int pagina) {
        if (arbol.estaVacio() || !datosValidos(nombre, pagina)) return false;
        arbol.agregarHijo(arbol.getRaiz(), nombre, pagina);
        return true;
    }

    /**sirve para almacenar un subtema bajo un tema existente. */
    public boolean registrarSubtema(String nombreTema, String nombre, int pagina) {
        if (!datosValidos(nombre, pagina)) return false;
        NodoIndice tema = arbol.buscar(nombreTema);
        if (tema == null || arbol.nivelDe(tema) != NIVEL_TEMA) return false;
        arbol.agregarHijo(tema, nombre, pagina);
        return true;
    }

    /**lista de temas priorizados antes de sus subtemas (por niveles). */
    public String generarListaTemas() {
        if (arbol.estaVacio()) return "(El índice está vacío)";
        StringBuilder sb = new StringBuilder();
        for (NodoIndice n : arbol.porNiveles()) {
            sb.append(formato(n)).append(System.lineSeparator());
        }
        return sb.toString();
    }

    /** Índice con estructura jerárquica (preorden con sangría), como en un libro. */
    public String mostrarIndice() {
        if (arbol.estaVacio()) return "(El índice está vacío)";
        StringBuilder sb = new StringBuilder();
        for (NodoIndice n : arbol.preorden()) {
            sb.append("    ".repeat(arbol.nivelDe(n))).append(formato(n))
              .append(System.lineSeparator());
        }
        return sb.toString();
    }

    /**Sirve para cantidad de subtemas del libro. */
    public int contarSubtemas() {
        return arbol.contarPorNivel(NIVEL_SUBTEMA);
    }

    public int contarTemas() {
        return arbol.contarPorNivel(NIVEL_TEMA);
    }

    private boolean datosValidos(String nombre, int pagina) {
        return nombre != null && !nombre.isBlank() && pagina > 0;
    }

    private String formato(NodoIndice n) {
        return n.getTitulo() + " ........ pág. " + n.getPagina();
    }
}
