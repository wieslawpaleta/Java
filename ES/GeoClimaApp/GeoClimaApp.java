package com.portfolio.geoclima; // Crea una carpeta/paquete llamado com.portfolio.geoclima para organizar el archivo (Creates a folder/package named com.portfolio.geoclima to organize the file)

import java.io.IOException; // Importa la clase para manejar errores de entrada/salida o de red (Imports the class to handle input/output or network errors)
import java.net.URI; // Importa la clase para representar una dirección web o API (Imports the class to represent a web or API address)
import java.net.http.HttpClient; // Importa el cliente para hacer peticiones a internet desde Java (Imports the client to make internet requests from Java)
import java.net.http.HttpRequest; // Importa la clase para construir la petición HTTP, como pedir datos (Imports the class to build the HTTP request, such as asking for data)
import java.net.http.HttpResponse; // Importa la clase para recibir y leer la respuesta del servidor (Imports the class to receive and read the server response)

public class GeoClimaApp { // Declara la clase principal del programa, que debe llamarse igual que el archivo (Declares the main class of the program, which must match the file name)

    public static void main(String[] args) { // Punto de entrada: aquí empieza a ejecutarse el programa cuando lo corres (Entry point: execution starts here when you run the program)
        String ciudad = "Katowice"; // Guarda el nombre de la ciudad en una variable de texto (Stores the city name in a text variable)
        double latitud = 50.2649; // Guarda la latitud geográfica (posición norte/sur) como número decimal (Stores the geographic latitude as a decimal number)
        double longitud = 19.0238; // Guarda la longitud geográfica (posición este/oeste) como número decimal (Stores the geographic longitude as a decimal number)

        String url = construirUrlClima(latitud, longitud); // Llama a la función construirUrlClima y guarda la dirección completa en url (Calls the construirUrlClima function and stores the full address in url)
        String respuestaJson = obtenerDatosApi(url); // Llama a obtenerDatosApi para descargar el texto JSON desde internet (Calls obtenerDatosApi to download the JSON text from the internet)

        if (respuestaJson != null) { // Revisa si la descarga funcionó y no devolvió nada vacío/nulo (Checks if the download worked and did not return null)
            double temperatura = extraerNumeroDespuesDe(respuestaJson, "\"temperature_2m\":"); // Busca la temperatura dentro del texto JSON y la convierte a número (Finds temperature inside the JSON text and converts it to a number)
            double viento = extraerNumeroDespuesDe(respuestaJson, "\"wind_speed_10m\":"); // Busca la velocidad del viento dentro del JSON y la convierte a número (Finds wind speed inside the JSON and converts it to a number)
            imprimirReporte(ciudad, latitud, longitud, temperatura, viento); // Llama a imprimirReporte para mostrar los datos bonitos en pantalla (Calls imprimirReporte to print formatted data on screen)
        } else { // Se ejecuta si obtenerDatosApi falló y devolvió null (Runs if obtenerDatosApi failed and returned null)
            System.out.println("No se pudo obtener el clima en este momento."); // Muestra un mensaje de error amigable en la consola (Prints a friendly error message to the console)
        } // Cierra el bloque else (Closes the else block)
    } // Cierra el método main (Closes the main method)

    public static String construirUrlClima(double latitud, double longitud) { // Función que arma la URL de la API usando latitud y longitud (Function that builds the API URL using latitude and longitude)
        return "https://api.open-meteo.com/v1/forecast?latitude=" // Empieza la dirección base de la API gratuita de clima Open-Meteo (Starts the base URL of the free Open-Meteo weather API)
                + latitud // Pega el valor de latitud en la dirección web (Appends the latitude value to the web address)
                + "&longitude=" // Añade el parámetro de longitud separado por & (Adds the longitude parameter separated by &)
                + longitud // Pega el valor de longitud en la dirección web (Appends the longitude value to the web address)
                + "&current=temperature_2m,wind_speed_10m"; // Pide específicamente temperatura actual y velocidad del viento actual (Specifically requests current temperature and current wind speed)
    } // Cierra la función construirUrlClima (Closes the construirUrlClima function)

    public static String obtenerDatosApi(String url) { // Función que conecta con la URL y devuelve el texto que responde el servidor (Function that connects to the URL and returns the text response from the server)
        HttpClient cliente = HttpClient.newHttpClient(); // Crea un cliente HTTP nuevo para hablar con servidores web (Creates a new HTTP client to talk to web servers)
        HttpRequest peticion = HttpRequest.newBuilder() // Empieza a configurar una petición HTTP usando el patrón builder (Starts configuring an HTTP request using the builder pattern)
                .uri(URI.create(url)) // Convierte el texto url en un URI válido y lo asigna a la petición (Converts the url text into a valid URI and assigns it to the request)
                .GET() // Indica que queremos pedir/leer datos (método HTTP GET) (Indicates we want to request/read data using the HTTP GET method)
                .build(); // Termina de construir el objeto HttpRequest listo para enviarse (Finishes building the HttpRequest object ready to be sent)
    }
}