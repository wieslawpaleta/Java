import java.util.ArrayList;
import java.util.List;

class Cochce {
    String marca;
    int cantidadProducida;

    public Coche(String marca, int cantidadProducida) {
        this.marca = marca;
        this.cantidadProducida = cantidadProducida;
    }
}

public class AnalizadorCoches {
    public static void main(String[] args) {
        List<Coche> produccion = new ArrayList<>();
        
        produccion.add(new Coche("Toyota", 1500));
        produccion.add(new Coche("Honda", 1200));
        produccion.add(new Coche("Ford", 950));
        produccion.add(new Coche("Nissa", 1800));

        int totalCoches = 0;
        Coche cocheMasProducido = produccion.get(0);

        for (Coche c : produccion) {
            totalCoches
        }
    }
}

public class AnalizadorCoches {
    
}
