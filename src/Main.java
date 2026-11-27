public class Main {
    public static void main(String[] args) {

        PortalNoticias portal = new PortalNoticias("Diario Digital Federal");

        // creamos lectores y un boletin automatico
        Observador ana = new Lector("Ana");
        Observador carlos = new Lector("Carlos");
        Observador sofia = new Lector("Sofia");
        Observador boletinTech = new BoletinResumen("Digest Tecnologia");

        // suscripciones selectivas por categoria tematica
        portal.suscribir("TECNOLOGIA", ana);
        portal.suscribir("ECONOMIA", ana);
        portal.suscribir("TECNOLOGIA", boletinTech);

        portal.suscribir("DEPORTES", carlos);

        portal.suscribir("TECNOLOGIA", sofia);
        portal.suscribir("DEPORTES", sofia);

        // 1. Noticia de Tecnologia: solo reciben aviso Ana, Sofia y el Boletin (Carlos no)
        portal.publicarNoticia(new Noticia(
                "Lanzan nueva arquitectura de procesadores de bajo consumo",
                "TECNOLOGIA",
                "Lucia Torres",
                "Mejora el rendimiento energetico en servidores y portatiles."
        ));

        // 2. Noticia de Deportes: solo reciben aviso Carlos y Sofia (Ana no)
        portal.publicarNoticia(new Noticia(
                "Se definio el cronograma de la proxima fecha del torneo",
                "DEPORTES",
                "Diego Alvarez",
                "Todos los encuentros se disputaran durante el fin de semana."
        ));

        // 3. Ana cancela su suscripcion a Economia antes de una publicacion en ese topico
        System.out.println("\n--- Ana cancela su suscripcion a ECONOMIA ---");
        portal.desuscribir("ECONOMIA", ana);

        portal.publicarNoticia(new Noticia(
                "Informe trimestral sobre exportaciones regionales",
                "ECONOMIA",
                "Valeria Ruiz",
                "Crecimiento sostenido en el sector agroindustrial."
        ));
    }
}
