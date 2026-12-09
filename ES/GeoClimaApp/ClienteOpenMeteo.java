import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class ClienteOpenMeteo {
    
    public String construirUrlGeocoding(String ciudad) {
        String ciudadCodificada = URLEncoder.encode(ciudad, StandardCharsets.UTF_8);
        return "https://geocoding-api.open-meteo.com/v1/search?name="
            + ciudadCodificada
            + "&count=1&language=es&format=json";
    }

    public String construirUrlClima(double latitud, double longitud) {
        return "https://api.open-meteo.com/v1/forecast?latitude="
            + latitud
            + "&longitude="
            + longitud
            + "&current=temperature_2m,wind_speed_10m";
    }

    public String obtenerDatosApi(String url) {
        HttpClient cliente = HttpClient.newHttpClient();
        HttpRequest peticion = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .GET()
            .build();

        try {
            HttpResponse<String> respuesta = cliente.send(peticion, HttpResponse.BodyHandlers.ofString());
            if (respuesta.statusCode() == 200) {
                return respuesta.body();
            } else {
                
            }
        }
    }
}
