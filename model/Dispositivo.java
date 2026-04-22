package model;

import java.util.ArrayList;

public class Dispositivo {
    String serie;
    double consumo;
    ArrayList<Evento> eventos;
    
    public Dispositivo(String serie, double consumo) {
        this.serie = serie;
        this.consumo = consumo;
        this.eventos = new ArrayList<>();
    }
    
    public String getSerie() {
        return serie;
    }
    
    public double getConsumo() {
        return consumo;
    }
    
    public void setConsumo(double nuevoConsumo) {
        this.consumo = nuevoConsumo;
    }
    
    public void agregarEvento(Evento e) {
        eventos.add(e);
    }
    
    public double calcularConsumoTotal() {
        double totalHoras = 0;
        for (int i = 0; i < eventos.size(); i++) {
            totalHoras = totalHoras + eventos.get(i).getDuracionHoras();
        }
        return totalHoras * consumo;
    }
}