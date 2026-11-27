import java.util.ArrayList;
import java.util.List;

public class Lector implements Observador {
    private final String nombre;
    private final List<Noticia> bandejaAvisos;

    public Lector(String nombre) {
        this.nombre = nombre;
        this.bandejaAvisos = new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public int getCantidadAvisos() { return bandejaAvisos.size(); }

    @Override
    public void actualizar(Noticia noticia) {
        bandejaAvisos.add(noticia);
        System.out.println("[Bandeja de " + nombre + "] Nuevo aviso en "
                + noticia.getCategoria().toUpperCase() + ": '" + noticia.getTitulo() + "'");
    }
}
