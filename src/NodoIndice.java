
public class NodoIndice {
    private String titulo;
    private int pagina;
    private NodoIndice izquierdo;
    private NodoIndice derecho;

    public NodoIndice(String titulo, int pagina) {
        this.titulo = titulo;
        this.pagina = pagina;
    }

    public String getTitulo() { return titulo; }
    public int getPagina() { return pagina; }
    public NodoIndice getIzquierdo() { return izquierdo; }
    public NodoIndice getDerecho() { return derecho; }
    public void setIzquierdo(NodoIndice izquierdo) { this.izquierdo = izquierdo; }
    public void setDerecho(NodoIndice derecho) { this.derecho = derecho; }
}
