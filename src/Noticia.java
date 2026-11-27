public class Noticia {
    private final String titulo;
    private final String categoria;
    private final String autor;
    private final String resumen;

    public Noticia(String titulo, String categoria, String autor, String resumen) {
        this.titulo = titulo;
        this.categoria = categoria;
        this.autor = autor;
        this.resumen = resumen;
    }

    public String getTitulo() { return titulo; }
    public String getCategoria() { return categoria; }
    public String getAutor() { return autor; }
    public String getResumen() { return resumen; }

    @Override
    public String toString() {
        return "[" + categoria.toUpperCase() + "] '" + titulo + "' (Por " + autor + ") - " + resumen;
    }
}
