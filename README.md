- Diseño de Software - Módulo 4
- Ejercitación 4.E.1 - Patrón Observer
Ejercicio 7: Sistema de Suscripción a Canales de Noticias Digitales
Contexto del problema:
Un portal de noticias en línea permite a los lectores suscribirse a diferentes categorías temáticas (Tecnología, Deportes, Economía). Cuando un redactor publica un artículo nuevo, solo los usuarios suscritos a esa categoría temática específica deben recibir la notificación en su bandeja de avisos.

Objetivo de aprendizaje:
Implementar un Observer que gestione suscripciones filtradas y selectivas bajo un entorno de múltiples tópicos de interés.

Requisitos funcionales:

Permitir que los usuarios se suscriban o cancelen su suscripción a categorías de noticias particulares.

Publicar un nuevo artículo especificando su categoría y asegurar que solo los usuarios registrados en ese tópico reciban el aviso.

Restricciones técnicas:

El sistema central de publicaciones debe actuar como un intermediario o gestor de eventos filtrados por clave temática.

Los clientes observadores deben implementar una interfaz unificada que reciba el objeto de la noticia publicada.
***
# Lógica y Funcionamiento del Programa:
Para resolver este ejercicio apliqué el patrón Observer organizado por tópicos temáticos, evitando enviar notificaciones globales innecesarias y entregando cada publicación únicamente a los lectores interesados en su categoría.

- Clase Noticia: Encapsula los datos de cada artículo publicado (título, categoría, autor y resumen) para enviarlo como objeto completo en cada notificación.

- Interfaz Observador: Define el contrato unificado actualizar(Noticia noticia) mediante el cual cualquier receptor recibe el artículo publicado.

- Interfaz CanalNoticias: Establece las operaciones suscribir(), desuscribir() y notificar() filtradas por categoría temática.

- Clase PortalNoticias: Implementa CanalNoticias y administra las suscripciones mediante un Map<String, List<Observador>> indexado por el nombre de la categoría. Al ejecutar publicarNoticia(), consulta exclusivamente la lista correspondiente a la categoría del artículo y notifica a sus suscriptores recorriendo una copia segura.

- Clases Lector y BoletinResumen: Son los observadores concretos. Lector almacena cada noticia recibida en su bandeja personal de avisos y BoletinResumen indexa automáticamente los artículos de la categoría a la que fue suscrito.

- Clase Main: En la prueba suscribí distintos lectores a Tecnología, Deportes y Economía, publiqué noticias en cada tópico verificando el filtrado selectivo y luego desuscribí a una lectora de Economía antes de publicar un artículo en esa sección.
***
# Ejecucion por consola
![Ejercicio7.png](Ejercicio7.png)