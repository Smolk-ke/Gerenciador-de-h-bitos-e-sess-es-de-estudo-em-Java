package servico;

import java.time.Duration;
import java.time.LocalDateTime;

public class Cronometro {
    private LocalDateTime inicio;

    public void iniciar(){
        inicio = LocalDateTime.now();
    }

    public int calcularMinutos(){
        Duration tempo = Duration.between(inicio, LocalDateTime.now());
        return (int) tempo.toMinutes();
    }

    public LocalDateTime getInicio(){
        return inicio;
    }
}