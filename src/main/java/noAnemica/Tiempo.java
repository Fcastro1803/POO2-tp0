package noAnemica;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Tiempo {
    private final LocalDateTime fechaHora;

    public Tiempo(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String imprimirFormatoLargo() {
        DateTimeFormatter largo = DateTimeFormatter.ofPattern("'Son las' HH 'horas, con' mm 'minutos y' ss 'segundos, del dia' EEEE d 'de' MMMM 'del año' yyyy");
        return fechaHora.format(largo);
    }

    public String imprimirFormatoCorto() {
        DateTimeFormatter corto = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return fechaHora.format(corto);
    }
}
