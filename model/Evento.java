package model;
import java.time.LocalDate;

public class Evento {
private LocalDate fecha ;
private double duracionHoras;

    public Evento(LocalDate fecha, double duracionHoras) {
        this.fecha = fecha;
        this.duracionHoras = duracionHoras;
    }

    public double getDuracionHoras() {
        return duracionHoras; 
    }
}