import java.util.Scanner; // Importa Scanner para leer el texto que el usuario escribe por consola (Imports Scanner to read text typed by user in console)

public class GeoClimaApp { // Clase principal que coordina la interacción con el usuario, la API y el historial (Main class that coordinates user interaction, API calls, and history)

    public static void main(String[] args) { // Punto de entrada donde inicia el programa (Entry point where the program starts)
        Scanner teclado = new Scanner(System.in); // Crea el lector de consola para recibir entradas del usuario (Creates console reader to receive user input)
        ClienteOpenMeteo clienteApi = new ClienteOpenMeteo(); // Crea el objeto encargado de consultar Open-Meteo y leer el JSON (Creates the object responsible for querying Open-Meteo and reading JSON)
        HistorialClima historial = new HistorialClima("historial_clima.txt"); // Crea el objeto encargado de guardar las consultas en historial_clima.txt (Creates the object responsible for saving queries to historial_clima.txt)

        while (true) { // Repite el menú de consulta hasta que el usuario escriba "salir" (Repeats the query loop until the user types "salir")
            System.out.print("\nEscribe el nombre de una ciudad (o 'salir' para terminar): "); // Solicita una ciudad o la palabra salir (Prompts for a city or the word salir)
            String ciudad = teclado.nextLine().trim(); // Lee la entrada del usuario y quita espacios al inicio y final (Reads user input and trims leading/trailing spaces)

            if (ciudad.equalsIgnoreCase("salir")) { // Comprueba si escribió "salir" sin importar mayúsculas o minúsculas (Checks if user typed "salir" ignoring case)
                System.out.println("¡Hasta luego! Revisa 'historial_clima.txt' para ver tu historial."); // Muestra despedida y recuerda el archivo de historial (Prints goodbye and mentions the history file)
                break; // Termina el bucle while para cerrar el programa (Breaks out of the while loop to exit the program)
            } // Cierra el condicional de salida (Closes exit condition)

            if (ciudad.isEmpty()) { // Verifica si presionó Enter sin escribir texto (Checks if user pressed Enter without typing text)
                System.out.println("No escribiste ninguna ciudad. Intenta de nuevo."); // Avisa que no se ingresó ningún nombre (Warns that no name was entered)
                continue; // Vuelve al inicio del bucle sin consultar la API (Jumps to start of loop without calling API)
            } // Cierra el condicional de entrada vacía (Closes empty-input condition)

            String urlGeo = clienteApi.construirUrlGeocoding(ciudad); // Pide a clienteApi la URL de geocodificación para la ciudad (Asks clienteApi for the geocoding URL for the city)
            String jsonGeo = clienteApi.obtenerDatosApi(urlGeo); // Descarga el JSON de geocodificación usando clienteApi (Downloads geocoding JSON using clienteApi)

            if (jsonGeo == null || !jsonGeo.contains("\"latitude\":") || !jsonGeo.contains("\"longitude\":")) { // Verifica si el JSON contiene coordenadas válidas (Checks if JSON contains valid coordinates)
                System.out.println("No se encontraron coordenadas para la ciudad: " + ciudad); // Informa que no se halló la ciudad (Reports that the city was not found)
                continue; // Pide otra ciudad en la siguiente vuelta del bucle (Asks for another city on next loop iteration)
            } // Cierra la validación de coordenadas (Closes coordinate validation)

            double latitud = clienteApi.extraerNumeroDespuesDe(jsonGeo, "\"latitude\":"); // Extrae la latitud usando clienteApi (Extracts latitude using clienteApi)
            double longitud = clienteApi.extraerNumeroDespuesDe(jsonGeo, "\"longitude\":"); // Extrae la longitud usando clienteApi (Extracts longitude using clienteApi)
            String pais = clienteApi.extraerTextoDespuesDe(jsonGeo, "\"country\":"); // Extrae el país usando clienteApi (Extracts country using clienteApi)
            String zonaHoraria = clienteApi.extraerTextoDespuesDe(jsonGeo, "\"timezone\":"); // Extrae la zona horaria usando clienteApi (Extracts time zone using clienteApi)

            String urlClima = clienteApi.construirUrlClima(latitud, longitud); // Construye la URL del pronóstico con las coordenadas (Builds forecast URL with coordinates)
            String respuestaJson = clienteApi.obtenerDatosApi(urlClima); // Descarga el JSON del clima actual (Downloads current weather JSON)

            if (respuestaJson != null) { // Verifica si se obtuvo respuesta del clima (Checks if a weather response was obtained)
                int inicioBloqueActual = respuestaJson.indexOf("\"current\":"); // Busca dónde empieza el bloque "current" en el JSON (Finds where the "current" block starts in JSON)
                String jsonActual = (inicioBloqueActual != -1) ? respuestaJson.substring(inicioBloqueActual) : respuestaJson; // Recorta el JSON desde "current": para evitar otros bloques (Slices JSON from "current": to avoid other blocks)

                double temperatura = clienteApi.extraerNumeroDespuesDe(jsonActual, "\"temperature_2m\":"); // Extrae la temperatura actual en °C (Extracts current temperature in °C)
                double viento = clienteApi.extraerNumeroDespuesDe(jsonActual, "\"wind_speed_10m\":"); // Extrae la velocidad del viento en km/h (Extracts wind speed in km/h)

                imprimirReporte(ciudad, pais, zonaHoraria, latitud, longitud, temperatura, viento); // Muestra el reporte en consola (Prints the report to the console)
                historial.guardarConsulta(ciudad, pais, zonaHoraria, latitud, longitud, temperatura, viento); // Guarda la consulta usando el objeto historial (Saves the query using the historial object)
            } else { // Si falló la descarga del clima (If weather download failed)
                System.out.println("No se pudo obtener el clima en este momento."); // Muestra mensaje de error de clima (Prints weather error message)
            } // Cierra el condicional del clima (Closes weather condition)
        } // Cierra el bucle while (Closes the while loop)

        teclado.close(); // Cierra el Scanner al terminar el programa (Closes Scanner when program finishes)
    } // Cierra el método main (Closes main method)

    public static void imprimirReporte(String ciudad, String pais, String zonaHoraria, double lat, double lon, double temp, double viento) { // Imprime el reporte completo en consola (Prints the full report to the console)
        System.out.println("=== REPORTE GEO-CLIMA ==="); // Muestra encabezado del reporte (Prints report header)
        System.out.println("Ciudad: " + ciudad); // Muestra la ciudad (Prints city)
        System.out.println("País: " + pais); // Muestra el país (Prints country)
        System.out.println("Zona horaria: " + zonaHoraria); // Muestra la zona horaria (Prints time zone)
        System.out.println("Coordenadas: " + lat + ", " + lon); // Muestra latitud y longitud (Prints latitude and longitude)
        System.out.println("Temperatura actual: " + temp + " °C"); // Muestra temperatura en °C (Prints temperature in °C)
        System.out.println("Viento actual: " + viento + " km/h"); // Muestra viento en km/h (Prints wind speed in km/h)
    } // Cierra imprimirReporte (Closes imprimirReporte)
} // Cierra la clase GeoClimaApp (Closes GeoClimaApp class)