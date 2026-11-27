public interface CanalNoticias {
    void suscribir(String categoria, Observador observador);
    void desuscribir(String categoria, Observador observador);
    void notificar(Noticia noticia);
}
