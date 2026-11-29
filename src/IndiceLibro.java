public class IndiceLibro {
    private static final int NIVEL_TEMA = 1;
    private static final int NIVEL_SUBTEMA = 2;

    private final ArbolBinario arbol = new ArbolBinario();

    //almacenar la unidad (raíz) con su página.
    public boolean registrarUnidad(String nombre, int pagina) {
        if (!datosValidos(nombre, pagina)) return false;
        arbol.insertarRaiz(nombre, pagina);
        return true;
    }

    // Almacena un tema bajo la unidad (máximo 2 temas).
    public boolean registrarTema(String nombre, int pagina) {
        if (arbol.estaVacio() || !datosValidos(nombre, pagina)
                || arbol.buscar(nombre) != null) return false;
        return arbol.agregarHijo(arbol.getRaiz(), nombre, pagina) != null;
    }

    // Almacena un subtema bajo un tema existente (máximo 2 subtemas por tema).
    public boolean registrarSubtema(String nombreTema, String nombre, int pagina) {
        if (!datosValidos(nombre, pagina) || arbol.buscar(nombre) != null) return false;
        NodoIndice tema = arbol.buscar(nombreTema);
        if (tema == null || arbol.nivelDe(tema) != NIVEL_TEMA) return false;
        return arbol.agregarHijo(tema, nombre, pagina) != null;
    }

    // lista con los temas antes que los subtemas (por niveles).
    public String generarListaTemas() {
        if (arbol.estaVacio()) return "(El índice está vacío)";
        StringBuilder sb = new StringBuilder();
        for (NodoIndice n : arbol.porNiveles()) {
            sb.append(formato(n)).append(System.lineSeparator());
        }
        return sb.toString();
    }

    // Índice con estructura jerárquica (preorden con sangría)
    public String mostrarIndice() {
        if (arbol.estaVacio()) return "(El índice está vacío)";
        StringBuilder sb = new StringBuilder();
        for (NodoIndice n : arbol.preorden()) {
            sb.append("    ".repeat(arbol.nivelDe(n))).append(formato(n))
              .append(System.lineSeparator());
        }
        return sb.toString();
    }

    // cantidad de subtemas del libro.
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
