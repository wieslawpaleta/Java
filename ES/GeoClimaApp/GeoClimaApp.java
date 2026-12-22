import java.util.Scanner; // Importa Scanner para leer texto escrito por el usuario en consola (Imports Scanner to read text typed by user in console)

public class GeoClimaApp { // Clase principal que coordina la consola, ClienteOpenMeteo e HistorialClima (Main class that coordinates console, ClienteOpenMeteo, and HistorialClima)

    public static void main(String[] args) { // Punto de entrada donde inicia el programa (Entry point where program starts)
        Scanner teclado = new Scanner(System.in); // Crea el lector de consola para recibir entradas del usuario (Creates console reader to receive user input)
        ClienteOpenMeteo clienteApi = new ClienteOpenMeteo(); // Crea el cliente encargado de consultar la API y armar DatosClima (Creates client responsible for querying API and building DatosClima)
        HistorialClima historial = new HistorialClima("historial_clima.txt"); // Crea el gestor que guarda los objetos DatosClima en archivo (Creates manager that saves DatosClima objects to file)

        while (true) { // Repite la consulta hasta que el usuario escriba "salir" (Repeats query until user types "salir")
            System.out.print("\nEscribe el nombre de una ciudad (o 'salir' para terminar): "); // Pide el nombre de la ciudad o la palabra salir (Prompts for a city name or the word salir)
            String ciudad = teclado.nextLine().trim(); // Lee la entrada del usuario y quita espacios sobrantes (Reads user input and trims extra spaces)

            if (ciudad.equalsIgnoreCase("salir")) { // Comprueba si escribió "salir" sin importar mayúsculas/minúsculas (Checks if user typed "salir" ignoring case)
                System.out.println("¡Hasta luego! Revisa 'historial_clima.txt' para ver tu historial."); // Muestra mensaje de despedida (Prints goodbye message)
                break; // Sale del bucle while para cerrar el programa (Exits while loop to close the program)
            } // Cierra el condicional de salida (Closes exit condition)

            if (ciudad.isEmpty()) { // Verifica si presionó Enter sin escribir texto (Checks if user pressed Enter without typing text)
                System.out.println("No escribiste ninguna ciudad. Intenta de nuevo."); // Muestra aviso de entrada vacía (Shows empty-input warning)
                continue; // Vuelve al inicio del bucle sin consultar la API (Jumps to start of loop without calling API)
            } // Cierra el condicional de entrada vacía (Closes empty-input condition)

            DatosClima datos = clienteApi.consultarClimaPorCiudad(ciudad); // Consulta ubicación y clima y recibe un objeto DatosClima (Queries location and weather and receives a DatosClima object)

            if (datos != null) { // Verifica si se obtuvo un objeto DatosClima válido (Checks if a valid DatosClima object was obtained)
                imprimirReporte(datos); // Muestra el reporte en consola usando el objeto datos (Prints report to console using datos object)
                historial.guardarConsulta(datos); // Guarda el objeto datos en historial_clima.txt (Saves datos object into historial_clima.txt)
            } else { // Si no se encontraron datos o falló la consulta (If no data was found or query failed)
                System.out.println("No se pudo obtener el clima para la ciudad: " + ciudad); // Muestra un mensaje claro de error (Prints a clear error message)
            } // Cierra el condicional de datos (Closes datos condition)
        } // Cierra el bucle while (Closes while loop)

        teclado.close(); // Cierra el Scanner al terminar el programa (Closes Scanner when program finishes)
    } // Cierra el método main (Closes main method)

    public static void imprimirReporte(DatosClima datos) { // Imprime en consola todos los datos actuales del objeto DatosClima (Prints all current fields of DatosClima object to console)
        System.out.println("=== REPORTE GEO-CLIMA ==="); // Muestra título del reporte (Prints report title)
        System.out.println("Ciudad: " + datos.getCiudad()); // Muestra la ciudad (Prints city)
        System.out.println("País: " + datos.getPais()); // Muestra el país (Prints country)
        System.out.println("Zona horaria: " + datos.getZonaHoraria()); // Muestra la zona horaria (Prints time zone)
        System.out.println("Coordenadas: " + datos.getLatitud() + ", " + datos.getLongitud()); // Muestra latitud y longitud (Prints latitude and longitude)
        System.out.println("Temperatura actual: " + datos.getTemperatura() + " °C"); // Muestra temperatura actual en °C (Prints current temperature in °C)
        System.out.println("Sensación térmica: " + datos.getSensacionTermica() + " °C"); // Muestra sensación térmica actual en °C (Prints current feels-like temperature in °C)
        System.out.println("Humedad relativa: " + datos.getHumedadRelativa() + " %"); // Muestra humedad relativa actual en % (Prints current relative humidity in %)
        System.out.println("Viento actual: " + datos.getViento() + " km/h"); // Muestra velocidad del viento en km/h (Prints current wind speed in km/h)
    } // Cierra imprimirReporte (Closes imprimirReporte)
} // Cierra la clase GeoClimaApp (Closes GeoClimaApp class)
