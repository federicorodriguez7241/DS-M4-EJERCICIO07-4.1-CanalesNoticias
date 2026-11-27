import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PortalNoticias implements CanalNoticias {
    private final String nombrePortal;
    private final Map<String, List<Observador>> suscriptoresPorCategoria;

    public PortalNoticias(String nombrePortal) {
        this.nombrePortal = nombrePortal;
        this.suscriptoresPorCategoria = new HashMap<>();
    }

    @Override
    public void suscribir(String categoria, Observador observador) {
        if (categoria == null || categoria.isEmpty() || observador == null) {
            return;
        }
        String clave = categoria.trim().toUpperCase();
        suscriptoresPorCategoria.putIfAbsent(clave, new ArrayList<>());

        List<Observador> lista = suscriptoresPorCategoria.get(clave);
        if (!lista.contains(observador)) {
            lista.add(observador);
        }
    }

    @Override
    public void desuscribir(String categoria, Observador observador) {
        if (categoria == null || categoria.isEmpty() || observador == null) {
            return;
        }
        String clave = categoria.trim().toUpperCase();
        List<Observador> lista = suscriptoresPorCategoria.get(clave);
        if (lista != null) {
            lista.remove(observador);
        }
    }

    @Override
    public void notificar(Noticia noticia) {
        String clave = noticia.getCategoria().trim().toUpperCase();
        List<Observador> suscriptores = suscriptoresPorCategoria.get(clave);

        if (suscriptores == null || suscriptores.isEmpty()) {
            System.out.println("-> Sin usuarios suscritos actualmente en la categoria " + clave + ".");
            return;
        }

        List<Observador> copiaSegura = new ArrayList<>(suscriptores);
        for (Observador oyente : copiaSegura) {
            oyente.actualizar(noticia);
        }
    }

    public void publicarNoticia(Noticia noticia) {
        if (noticia == null) {
            return;
        }
        System.out.println("\n[" + nombrePortal + "] Nueva publicacion -> " + noticia.toString());
        notificar(noticia);
    }
}