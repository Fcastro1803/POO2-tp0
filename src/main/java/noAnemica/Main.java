package noAnemica;

import java.time.LocalDateTime;

public class Main {
    static void main(String[] arg) {
        Tiempo tiempo = new Tiempo(LocalDateTime.now());

        System.out.println("Fecha formato corto: " + tiempo.imprimirFormatoCorto());
        System.out.println("Fecha formato largo: " + tiempo.imprimirFormatoLargo());

    }
}
