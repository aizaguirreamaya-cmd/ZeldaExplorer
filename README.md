# ZELDA EXPLORER — AVANCE 2 DE DESARROLLO DE APLICACIONES MÓVILES I

Este ZIP contiene un **proyecto Android Studio**, no solamente los archivos Kotlin. El proyecto se basa en la práctica de navegación (`navegacion.rar`) e incorpora 5 pantallas, 6 endpoints de la Zelda API y un repositorio que centraliza las consultas.

## Pantallas implementadas (5)

1. `HomeScreen.kt`: inicio y navegación hacia las secciones.
2. `GamesScreen.kt`: lista de juegos consultada a la API, búsqueda local y selección de juego.
3. `CharactersScreen.kt`: lista de personajes de la API, búsqueda local y selección.
4. `DungeonsScreen.kt`: lista de mazmorras de la API, búsqueda local y selección.
5. `DetailScreen.kt`: consulta el detalle del juego, personaje o mazmorra seleccionado y permite volver.

Las 4 pantallas principales se encuentran en la barra de navegación inferior. `DetailScreen` aparece cuando pulsas un elemento de cualquiera de las listas; por eso hay **5 pantallas aunque la barra tenga 4 botones**.

## Consumo de endpoints

URL base: `https://zelda.fanapis.com/api/`

- `GET games?limit=50`
- `GET games/{id}`
- `GET characters?limit=50`
- `GET characters/{id}`
- `GET dungeons?limit=50`
- `GET dungeons/{id}`

La búsqueda por nombre se efectúa **sobre los 50 resultados recibidos**, no en todo el catálogo remoto. Se utiliza Retrofit, DTO con serialización Kotlin y `ZeldaRepository.kt`.

## Cómo abrirlo correctamente en Android Studio (Windows)

1. Descarga y **extrae todo** el ZIP en una carpeta, por ejemplo `Documentos/Zelda_Movil1_Avance_5_Pantallas`.
2. Abre Android Studio y pulsa **Open** (o **File > Open**).
3. Selecciona **la carpeta raíz** `Zelda_Movil1_Avance_5_Pantallas` (la que contiene `settings.gradle.kts`, `build.gradle.kts`, `gradlew.bat` y `app`). No selecciones `app`, `src`, `java` ni un archivo Kotlin.
4. Si aparece la advertencia de confianza, acepta únicamente si confías en los archivos de este proyecto.
5. Asegúrate de tener **Android SDK Platform 35** y un JDK 17 compatible. Configura el JDK en `Settings > Build, Execution, Deployment > Build Tools > Gradle > Gradle JDK`. El **JDK incluido con Android Studio** suele funcionar si es compatible.
6. Haz clic en **Sync Project with Gradle Files** (símbolo del elefante) y permite la descarga de Gradle y dependencias. La primera sincronización necesita Internet.
7. En **Tools > Device Manager**, inicia un emulador Android o conecta un celular con depuración USB. Arriba, elige configuración **app** y pulsa **Run ▶**.
8. Prueba Inicio, Juegos, Personajes, Mazmorras; pulsa una ficha en las listas para ir a la quinta pantalla: Detalles.

### Si falla algo

- **Solo aparecen archivos, no el proyecto:** abriste una subcarpeta; vuelve a `File > Open` y elige la carpeta donde está `settings.gradle.kts`.
- **No encuentra Android SDK:** abre `Tools > SDK Manager`, instala API 35 y deja que Android Studio cree `local.properties`.
- **Fallo de JDK/versión de Java:** en configuración de Gradle usa JDK 17.
- **No resuelve las dependencias:** comprueba Internet y desactiva Gradle Offline Mode.
- **Lista vacía/HTTP error:** el emulador necesita Internet y la API pública debe estar disponible.
- **No se ejecuta en el emulador:** comprueba que selecciones la configuración `app`.

## Carpetas esenciales

```text
Zelda_Movil1_Avance_5_Pantallas/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       └── java/com/example/navegacion/
│           ├── MainActivity.kt
│           ├── navigation/              (Destinos y NavHost)
│           ├── data/remote/dto/         (GameDto, CharacterDto, DungeonDto)
│           ├── data/remote/service/     (ZeldaService: 6 endpoints)
│           ├── data/remote/client/      (ApiClient: Retrofit)
│           ├── data/repository/         (ZeldaRepository)
│           └── ui/theme/screens/        (5 pantallas y componentes comunes)
├── gradle/wrapper/
├── settings.gradle.kts
├── build.gradle.kts
└── gradlew.bat
```

## Nota importante sobre Gradle

El proyecto contiene `gradlew.bat`, `gradlew` y propiedades que fijan **Gradle 8.11.1**. El JAR de arranque incluido es un lanzador **no oficial** preparado para Java 17 que descarga y verifica mediante SHA-256 el ZIP oficial de Gradle. No es el Gradle Wrapper oficial generado por Gradle. Si tu profesor requiere exactamente el Wrapper oficial, desde una instalación de Gradle de confianza puedes regenerarlo con `gradle wrapper --gradle-version 8.11.1` y reemplazar el JAR y scripts. La verificación que aquí se realizó cubre estructura, archivos, clase de arranque Java 17 y consistencia estática: **no se ha compilado en Android Studio ni ejecutado en un emulador**.

### Para publicar en GitHub después

El ZIP se entrega listo para descomprimir; **aún no está publicado en GitHub**. Puedes crear un repositorio remoto vacío e importar este proyecto. El archivo `.gitignore` excluye compilaciones y rutas locales de Android Studio.

**Documentación de la API:**
- https://docs.zelda.fanapis.com/docs/games
- https://docs.zelda.fanapis.com/docs/characters
- https://docs.zelda.fanapis.com/docs/dungeons
