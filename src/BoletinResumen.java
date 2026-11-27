public class BoletinResumen implements Observador {
    private final String nombreBoletin;

    public BoletinResumen(String nombreBoletin) {
        this.nombreBoletin = nombreBoletin;
    }

    @Override
    public void actualizar(Noticia noticia) {
        System.out.println("[Boletin Automatico - " + nombreBoletin + "] Articulo indexado: '"
                + noticia.getTitulo() + "' | Autor: " + noticia.getAutor());
    }
}