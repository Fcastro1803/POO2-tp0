package anemica;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {
        LocalDateTime fechaHora = LocalDateTime.now();
        Tiempo tiempo = new Tiempo();
        tiempo.setFechaHora(fechaHora);

        DateTimeFormatter corto = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        DateTimeFormatter largo = DateTimeFormatter.ofPattern("'Son las' HH 'horas, con' mm 'minutos y' ss 'segundos, del dia' EEEE d 'de' MMMM 'del año' yyyy");

        System.out.println("Formato Corto: " + tiempo.getFechaHora().format(corto));
        System.out.println("Formato Largo: " + tiempo.getFechaHora().format(largo));

    }
}
