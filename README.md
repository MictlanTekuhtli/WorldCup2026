# World Cup 2026 App

Aplicación Android desarrollada en Kotlin que muestra los 48 equipos participantes en la Copa Mundial de la FIFA 2026 y permite consultar la plantilla de jugadores de cada selección.

La app consume una API REST de fútbol y cumple con los requerimientos de la actividad académica correspondiente.

<p align="center">
  <img src="https://img.shields.io/badge/Android-7.0%2B-brightgreen" alt="API mínimo 24">
  <img src="https://img.shields.io/badge/language-Kotlin-blueviolet" alt="Kotlin">
  <img src="https://img.shields.io/badge/UI-XML-orange" alt="XML UI">
</p>

## 📋 Características

- Lista de los 48 equipos del Mundial 2026 con bandera, país y año de fundación.
- Visualización de la plantilla de jugadores al seleccionar un equipo.
- Navegación entre pantallas con botón de retroceso.
- Indicadores de carga y manejo de errores de red.
- Ocultación segura de la API Key mediante `local.properties`.
- Soporte para pantallas con notch y bordes redondeados.
- Totalmente libre de cadenas hardcodeadas (strings en recursos XML).

## 🛠 Tecnologías utilizadas

| Tecnología / Librería | Uso |
|-----------------------|-----|
| Kotlin | Lenguaje principal |
| Android Architecture Components (ViewModel + LiveData) | Arquitectura MVVM |
| Retrofit 2 + Gson | Consumo de API REST |
| Glide | Carga de imágenes |
| RecyclerView + CardView | Listas dinámicas |
| ViewBinding | Vinculación de vistas |
| OkHttp (opcional en versión final) | Interceptor para cabeceras HTTP |

## 📁 Estructura del proyecto

```
com.mictlantkl.worldcup2026
├── data
│   ├── model          // TeamsResponse, TeamWrapper, SquadResponse, Player
│   ├── remote         // ApiService, RetrofitClient
│   └── repository     // TeamRepository
├── ui
│   ├── adapters       // TeamAdapter, PlayerAdapter
│   ├── fragments      // TeamListFragment, SquadFragment
│   └── viewmodels     // TeamListViewModel, SquadViewModel
├── util               // NetworkUtils
└── MainActivity.kt
```

## ⚙️ Configuración del proyecto

### 1. Clonar el repositorio

```bash
gh repo clone MictlanTekuhtli/WorldCup2026
```

### 2. Agregar tu API Key (solo si usas el endpoint oficial)

Este proyecto está preparado para funcionar con los **endpoints alternativos proporcionados por el profesor**, que no requieren clave. Si deseas usar la API oficial de [api-sports.io](https://api-sports.io):

1. Crea el archivo `local.properties` en la raíz del proyecto (junto a `settings.gradle.kts`).
2. Agrega la línea:

```
API_SPORTS_KEY=tu_clave_real_sin_comillas
```

3. Cambia en `RetrofitClient.kt` la URL base por `https://v3.football.api-sports.io/` y descomenta el interceptor de `OkHttpClient`.

### 3. Abrir con Android Studio

Abre la carpeta del proyecto en Android Studio (Android Studio Panda 3 | 2025.3.3 ). Deja que sincronice las dependencias de Gradle.

## 🔌 Endpoints utilizados

### Lista de equipos
```
GET https://www.computomovil.com/2026-2/teams2026.php?league=1&season=2026
```
Devuelve los 48 equipos participantes con su bandera y datos.

### Plantilla de jugadores
```
GET https://www.computomovil.com/2026-2/squads.php?team={id}
```
*Nota:* Durante el desarrollo, este endpoint siempre devuelve la plantilla de México independientemente del `id` enviado.

La migración a los endpoints oficiales se describe en la sección anterior.

## 🎨 Interfaz

- **ActionBar** con título "World Cup 2026" y botón de retroceso en la pantalla de detalle.
- **Lista de equipos:** tarjetas con bandera, nombre del país, código FIFA y año de fundación.
- **Vista de jugadores:** cabecera con bandera grande y nombre del equipo, seguida de la lista de jugadores con foto, dorsal, posición y edad.
- Se adapta a pantallas con notch y bordes redondeados.

## 🔒 Manejo de errores

- Verificación de conectividad antes de cada petición mediante `NetworkUtils`.
- Mensaje de error claro cuando no hay conexión.
- ProgressBar durante la carga.

## 📱 Capturas de pantalla

| Lista de equipos | Plantilla de jugadores |
|------------------|------------------------|
| ![lista](screenshots/lista_equipos.jpg) | ![plantilla](screenshots/plantilla_jugadores.jpg) |

## 📄 Licencia

Este proyecto es de uso académico. Consulta con tu institución sobre los derechos de distribución.

---

Desarrollado con ❤️ por Diego Lopez para la actividad "World Cup 2026 App" de la materia de computo movil 2026-2.
