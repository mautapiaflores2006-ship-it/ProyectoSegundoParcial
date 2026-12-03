# Explorador de Naturaleza y Clima (variante para JDK 25)

App Android (Kotlin, Jetpack Compose, MVVM) que integra tres APIs con Retrofit y las guarda en Room para funcionar sin conexión.

- Open-Meteo: clima actual de La Paz (-16.5, -68.15, America/La_Paz)
- Dog CEO API: razas y subrazas de perros
- Cat Facts: datos curiosos de gatos

## Entorno
Gradle 9.1.0, AGP 8.13.2, Kotlin 2.2.21, KSP 2.2.21-2.0.4, Room 2.8.4, Compose BOM 2026.04.01, compileSdk/targetSdk 36, minSdk 24, Java 17 como destino.
Gradle 9.1 corre con JDK 17 hasta 25.

## Estructura (app/src/main/java/com/upb/explorador)
- data/remote: DTO, servicios Retrofit (ClimaService, PerrosService, GatosService), clientes (OpenMeteoApiClient, DogCeoApiClient, CatFactsApiClient), FabricaRetrofit
- data/local: entidades, DAO y AppDatabase (registro_clima, raza_perro, subraza_perro, dato_gato)
- data/repository: ExploradorRepository (APIs + Room)
- data/Mapeadores.kt: DTO, Entity y modelo de dominio
- model, util, ui
