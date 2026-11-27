# Music & Gaming

Aplicación Android básica en Kotlin y Jetpack Compose que consume dos APIs REST públicas.

## Pantallas
- Música: busca una canción o artista, muestra un resultado con portada, canción, artista y álbum. Enlace de referencia a iTunes.
- Videojuegos: busca por título en el catálogo FreeToGame, muestra un resultado con imagen, género y plataforma.

## APIs
| API | URL base | Endpoint |
|---|---|---|
| iTunes | https://itunes.apple.com/ | search?term=queen&entity=song&limit=1&explicit=No |
| FreeToGame | https://www.freetogame.com/api/ | games |

Documentación: [iTunes](https://performance-partners.apple.com/search-api) · [FreeToGame](https://www.freetogame.com/api-doc)

iTunes entrega un objeto con la clave results. FreeToGame entrega una lista directamente; se filtra por título en Kotlin. Ambas consultas muestran solo el primer resultado. No hay reproducción de audio, registro, descargas de juegos ni pagos.

## Estructura
- model: objetos que representan el JSON.
- data/remote: RetrofitClient y los dos servicios HTTP.
- data: repositorios que consultan las APIs.
- ui: pantallas y ViewModels.
- MainActivity: punto de entrada.

## Ejecutar
1. Clonar este repositorio.
2. Abrir la carpeta raíz en Android Studio.
3. Usar JDK 17, Android SDK 34 y el Gradle Wrapper 8.7 incluido.
4. Sincronizar Gradle y ejecutar en emulador o teléfono con Internet.

## Cambios rápidos
- URL: RetrofitClient.kt
- Endpoint y parámetros: ItunesApiService.kt o FreeToGameApiService.kt
- Atributos JSON: Cancion.kt o Juego.kt
- Cantidad o filtro: MusicaRepository.kt o JuegosRepository.kt
- Diseño: MusicaScreen.kt, JuegosScreen.kt, MenuScreen.kt

Créditos: datos musicales de iTunes; datos de juegos de FreeToGame. Proyecto educativo. Compilación y funcionamiento de red pendientes de verificar en Android Studio.
