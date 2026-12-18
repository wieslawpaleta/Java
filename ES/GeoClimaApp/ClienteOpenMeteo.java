import java.io.IOException; // Importa IOException para manejar errores de red o conexión (Imports IOException to handle network or connection errors)
import java.net.URI; // Importa URI para representar direcciones web de las APIs (Imports URI to represent API web addresses)
import java.net.URLEncoder; // Importa URLEncoder para codificar nombres de ciudades en la URL (Imports URLEncoder to encode city names in the URL)
import java.net.http.HttpClient; // Importa HttpClient para enviar peticiones HTTP desde Java (Imports HttpClient to send HTTP requests from Java)
import java.net.http.HttpRequest; // Importa HttpRequest para construir peticiones HTTP (Imports HttpRequest to build HTTP requests)
import java.net.http.HttpResponse; // Importa HttpResponse para leer respuestas del servidor (Imports HttpResponse to read server responses)
import java.nio.charset.StandardCharsets; // Importa UTF-8 para codificar texto sin perder caracteres (Imports UTF-8 to encode text without losing characters)

public class ClienteOpenMeteo { // Clase encargada de consultar Open-Meteo y construir objetos DatosClima (Class responsible for querying Open-Meteo and building DatosClima objects)

    public DatosClima consultarClimaPorCiudad(String ciudad) { // Coordina geocodificación y clima para devolver un DatosClima (Coordinates geocoding and weather to return a DatosClima object)
        String urlGeo = construirUrlGeocoding(ciudad); // Construye la URL para buscar ubicación de la ciudad (Builds URL to search city location)
        String jsonGeo = obtenerDatosApi(urlGeo); // Descarga el JSON de geocodificación desde Open-Meteo (Downloads geocoding JSON from Open-Meteo)

        if (jsonGeo == null || !jsonGeo.contains("\"latitude\":") || !jsonGeo.contains("\"longitude\":")) { // Verifica si el JSON tiene coordenadas válidas (Checks if JSON has valid coordinates)
            return null; // Devuelve null si no se pudo ubicar la ciudad (Returns null if the city could not be located)
        } // Cierra la validación de coordenadas (Closes coordinate validation)

        double latitud = extraerNumeroDespuesDe(jsonGeo, "\"latitude\":"); // Extrae la latitud numérica (Extracts numeric latitude)
        double longitud = extraerNumeroDespuesDe(jsonGeo, "\"longitude\":"); // Extrae la longitud numérica (Extracts numeric longitude)
        String pais = extraerTextoDespuesDe(jsonGeo, "\"country\":"); // Extrae el nombre del país (Extracts country name)
        String zonaHoraria = extraerTextoDespuesDe(jsonGeo, "\"timezone\":"); // Extrae la zona horaria (Extracts time zone)

        String urlClima = construirUrlClima(latitud, longitud); // Construye la URL del pronóstico con las coordenadas (Builds forecast URL with coordinates)
        String respuestaJson = obtenerDatosApi(urlClima); // Descarga el JSON del clima actual (Downloads current weather JSON)

        if (respuestaJson == null) { // Revisa si falló la consulta del clima (Checks if weather query failed)
            return null; // Devuelve null si no se obtuvieron datos del clima (Returns null if weather data was not obtained)
        } // Cierra la comprobación de respuestaJson (Closes respuestaJson check)

        int inicioBloqueActual = respuestaJson.indexOf("\"current\":"); // Busca dónde empieza el bloque "current" en el JSON (Finds where the "current" block starts in JSON)
        String jsonActual = (inicioBloqueActual != -1) ? respuestaJson.substring(inicioBloqueActual) : respuestaJson; // Recorta el JSON desde "current": para evitar otros bloques (Slices JSON from "current": to avoid other blocks)

        double temperatura = extraerNumeroDespuesDe(jsonActual, "\"temperature_2m\":"); // Extrae la temperatura actual en °C (Extracts current temperature in °C)
        double viento = extraerNumeroDespuesDe(jsonActual, "\"wind_speed_10m\":"); // Extrae la velocidad del viento actual en km/h (Extracts current wind speed in km/h)
        String pais = extraerTextoDespuesDe(jsonGeo, "\"country\":");
        String zonaHoraria = extraerTextoDespuesDe(jsonGeo, "\"timezone\":");

        String urlClima = construirUrlClima(latitud, longitud);
        String respuestaJson = obtenerDatosApi(urlClima);

        if (respuestaJson == null) {
            return null;
        }

        int inicioBloqueActual = respuestaJson.indexOf("\"current\":");

        return new DatosClima(ciudad, pais, zonaHoraria, latitud, longitud, temperatura, viento); // Crea y devuelve el objeto DatosClima completo (Creates and returns the complete DatosClima object)
    } // Cierra consultarClimaPorCiudad (Closes consultarClimaPorCiudad)

    public String construirUrlGeocoding(String ciudad) { // Construye la URL para buscar coordenadas, país y zona horaria (Builds URL to search coordinates, country, and time zone)
        String ciudadCodificada = URLEncoder.encode(ciudad, StandardCharsets.UTF_8); // Codifica espacios o caracteres especiales para la URL (Encodes spaces or special characters for the URL)
        return "https://geocoding-api.open-meteo.com/v1/search?name=" // URL base de geocodificación de Open-Meteo (Base geocoding URL of Open-Meteo)
                + ciudadCodificada // Añade la ciudad codificada (Appends encoded city)
                + "&count=1&language=es&format=json"; // Pide 1 resultado en español y formato JSON (Requests 1 result in Spanish and JSON format)
    } // Cierra construirUrlGeocoding (Closes construirUrlGeocoding)

    public String construirUrlClima(double latitud, double longitud) { // Construye la URL del clima usando latitud y longitud (Builds weather URL using latitude and longitude)
        return "https://api.open-meteo.com/v1/forecast?latitude=" // URL base del pronóstico de Open-Meteo (Base forecast URL of Open-Meteo)
                + latitud // Añade la latitud en formato numérico (Appends numeric latitude)
                + "&longitude=" // Añade el parámetro longitude (Appends longitude parameter)
                + longitud // Añade la longitud en formato numérico (Appends numeric longitude)
                + "&current=temperature_2m,wind_speed_10m"; // Pide temperatura y viento actuales (Requests current temperature and wind speed)
    } // Cierra construirUrlClima (Closes construirUrlClima)

    public String obtenerDatosApi(String url) { // Envía una petición HTTP GET y devuelve el cuerpo de respuesta (Sends an HTTP GET request and returns the response body)
        HttpClient cliente = HttpClient.newHttpClient(); // Crea un cliente HTTP estándar de Java (Creates a standard Java HTTP client)
        HttpRequest peticion = HttpRequest.newBuilder() // Comienza a construir la petición HTTP (Starts building the HTTP request)
                .uri(URI.create(url)) // Asigna la dirección URI creada desde la URL (Sets URI address created from URL)
                .GET() // Indica método HTTP GET para leer datos (Specifies HTTP GET method to read data)
                .build(); // Construye el objeto HttpRequest final (Builds the final HttpRequest object)

        try { // Intenta hacer la llamada de red controlando fallos (Attempts the network call while handling failures)
            HttpResponse<String> respuesta = cliente.send(peticion, HttpResponse.BodyHandlers.ofString()); // Envía la petición y lee la respuesta como String (Sends request and reads response as String)
            if (respuesta.statusCode() == 200) { // Revisa si el código de respuesta es 200 OK (Checks if response status code is 200 OK)
                return respuesta.body(); // Devuelve el texto JSON recibido (Returns received JSON text)
            } else { // Si el servidor respondió con otro código HTTP (If server responded with another HTTP code)
                System.out.println("Error HTTP: " + respuesta.statusCode()); // Imprime el código HTTP recibido (Prints received HTTP code)
                return null; // Devuelve null porque la respuesta no fue 200 (Returns null because status was not 200)
            } // Cierra el if/else del código HTTP (Closes HTTP status if/else)
        } catch (IOException | InterruptedException e) { // Captura fallos de conexión o interrupciones del hilo (Catches connection failures or thread interruptions)
            System.out.println("Error de conexión: " + e.getMessage()); // Muestra el detalle del error en consola (Prints error details in console)
            return null; // Devuelve null indicando que falló la petición (Returns null indicating the request failed)
        } // Cierra el bloque catch (Closes catch block)
    } // Cierra obtenerDatosApi (Closes obtenerDatosApi)

    public String extraerTextoDespuesDe(String textoJson, String clave) { // Busca una clave y lee el texto entre comillas justo después (Finds a key and reads quoted text right after it)
        int indiceClave = textoJson.indexOf(clave); // Busca en qué posición aparece la clave (Finds the index where the key appears)
        if (indiceClave == -1) { // Si no encuentra la clave (If key is not found)
            return "No disponible"; // Devuelve texto por defecto seguro (Returns safe default text)
        } // Cierra el if de clave ausente (Closes missing-key if block)
        int primeraComilla = textoJson.indexOf('"', indiceClave + clave.length()); // Busca la comilla de apertura del texto (Finds opening quote of the text)
        if (primeraComilla == -1) { // Si no encuentra comilla inicial (If no opening quote is found)
            return "No disponible"; // Devuelve texto por defecto seguro (Returns safe default text)
        } // Cierra el if de comilla inicial (Closes opening-quote if block)
        int segundaComilla = textoJson.indexOf('"', primeraComilla + 1); // Busca la comilla de cierre del texto (Finds closing quote of the text)
        if (segundaComilla == -1) { // Si no encuentra comilla final (If no closing quote is found)
            return "No disponible"; // Devuelve texto por defecto seguro (Returns safe default text)
        } // Cierra el if de comilla final (Closes closing-quote if block)
        return textoJson.substring(primeraComilla + 1, segundaComilla); // Devuelve el texto limpio entre ambas comillas (Returns clean text between both quotes)
    } // Cierra extraerTextoDespuesDe (Closes extraerTextoDespuesDe)

    public double extraerNumeroDespuesDe(String textoJson, String clave) { // Busca una clave y extrae el número que sigue (Finds a key and extracts the number after it)
        int indiceClave = textoJson.indexOf(clave); // Busca en qué posición aparece la clave (Finds the index where the key appears)
        if (indiceClave == -1) { // Si no encuentra la clave (If key is not found)
            return 0.0; // Devuelve 0.0 por seguridad (Returns 0.0 safely)
        } // Cierra el if de clave ausente (Closes missing-key if block)
        int inicioBusqueda = indiceClave + clave.length(); // Calcula la posición justo después de la clave (Calculates position right after the key)
        StringBuilder numeroTexto = new StringBuilder(); // Acumula los caracteres que forman el número (Accumulates characters forming the number)
        for (int i = inicioBusqueda; i < textoJson.length(); i++) { // Recorre el texto desde la clave hacia adelante (Loops forward through text from the key)
            char c = textoJson.charAt(i); // Obtiene el carácter en la posición i (Gets character at index i)
            if (Character.isDigit(c) || c == '.' || c == '-') { // Acepta dígitos, punto decimal o signo negativo (Accepts digits, decimal point, or minus sign)
                numeroTexto.append(c); // Añade el carácter válido al número (Appends valid character to number)
            } else if (numeroTexto.length() > 0) { // Si ya empezó el número y llega otro carácter, termina (If number already started and another char arrives, stop)
                break; // Sale del bucle al terminar el número (Exits loop once number ends)
            } // Cierra el condicional de caracteres (Closes character condition)
        } // Cierra el bucle for (Closes for loop)
        if (numeroTexto.length() == 0) { // Si no se leyó ningún dígito válido (If no valid digit was read)
            return 0.0; // Devuelve 0.0 para evitar errores de parseo (Returns 0.0 to avoid parse errors)
        } // Cierra el if de número vacío (Closes empty-number if block)
        return Double.parseDouble(numeroTexto.toString()); // Convierte el texto numérico en double (Converts numeric text into double)
    } // Cierra extraerNumeroDespuesDe (Closes extraerNumeroDespuesDe)
} // Cierra la clase ClienteOpenMeteo (Closes ClienteOpenMeteo class)
