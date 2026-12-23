# GeoClimaApp (Java CLI Portfolio Project)

> **Español:** Aplicación de consola en Java que consulta las APIs gratuitas de **Open-Meteo** (geocodificación y clima actual), muestra país, zona horaria, coordenadas, temperatura, sensación térmica, humedad relativa y viento, y guarda cada consulta en `historial_clima.txt`.  
> **English:** Java CLI application that queries the free **Open-Meteo** APIs (geocoding and current weather), displays country, time zone, coordinates, temperature, feels-like temperature, relative humidity, and wind speed, and logs every query to `historial_clima.txt`.

---

## Características / Features

- **Español:**
  - Búsqueda de ciudad por consola con `Scanner` y resolución automática de coordenadas vía Open-Meteo Geocoding API.
  - Consulta de clima actual con `HttpClient` estándar de Java (sin librerías externas ni API key).
  - Bucle interactivo (`while`) con comando `salir` para encadenar consultas.
  - Persistencia en `historial_clima.txt` con fecha y hora (`LocalDateTime`) usando `try-with-resources` y `BufferedWriter`.
  - Arquitectura orientada a objetos con modelo `DatosClima` (y `@Override toString()`), `ClienteOpenMeteo`, `HistorialClima` y `GeoClimaApp`.
- **English:**
  - Interactive city input via `Scanner` with automatic coordinate lookup using Open-Meteo Geocoding API.
  - Current weather fetching using Java's built-in `HttpClient` (no external libraries or API key required).
  - Interactive `while` loop with a `salir` command for multiple queries in one session.
  - File persistence in `historial_clima.txt` with timestamps (`LocalDateTime`) via `try-with-resources` and `BufferedWriter`.
  - Object-oriented structure with `DatosClima` model (including `@Override toString()`), `ClienteOpenMeteo`, `HistorialClima`, and `GeoClimaApp`.

---

## Estructura del proyecto / Project Structure

```text
GeoClimaApp/
├── DatosClima.java        # Modelo con atributos, getters y toString() / Model with fields, getters, and toString()
├── ClienteOpenMeteo.java  # Peticiones HTTP GET y extracción de datos JSON / HTTP GET requests and JSON extraction
├── HistorialClima.java    # Escritura del historial en archivo .txt / Appends query history to a .txt file
├── GeoClimaApp.java       # Punto de entrada y bucle interactivo CLI / Entry point and interactive CLI loop
└── README.md              # Documentación del proyecto / Project documentation
