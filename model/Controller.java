package model;

import java.time.LocalDate;

public class Controller {

    private Dispositivo[][] edificio;
    
    public Controller() {
        edificio = new Dispositivo[12][4];
    }
    

    public boolean agregarDispositivo(int piso, String serial, double consumo) {
    
        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < 4; j++) {
                if (edificio[i][j] != null && edificio[i][j].getSerie().equals(serial)) {
                return false;
                }
            }
        }
        
        
        for (int col = 0; col < 4; col++) {
            if (edificio[piso][col] == null) {
                edificio[piso][col] = new Dispositivo(serial, consumo);
                return true;
            }
        }
        return false;
    }
    
    
    public boolean registrarEvento(String serial, LocalDate fecha, double horas) {
        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < 4; j++) {
                if (edificio[i][j] != null && edificio[i][j].getSerie().equals(serial)) {
                    edificio[i][j].agregarEvento(new Evento(fecha, horas));
                    return true;
                }
            }
        }
        return false;
    }
    
    
    public boolean actualizarConsumo(String serial, double nuevoConsumo) {
        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < 4; j++) {
                if (edificio[i][j] != null && edificio[i][j].getSerie().equals(serial)) {
                    edificio[i][j].setConsumo(nuevoConsumo);
                    return true;
                }
            }
        }
        return false;
    }
    
    
    public double calcularConsumoTotal(String serial) {
        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < 4; j++) {
                if (edificio[i][j] != null && edificio[i][j].getSerie().equals(serial)) {
                    return edificio[i][j].calcularConsumoTotal();
                }
            }
        }
        return -1;
    }
    
    
    public String[] menorConsumo() {
        String serieMenor = null;
        int pisoMenor = -1;
        double menor = Double.MAX_VALUE;
        
        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < 4; j++) {
                if (edificio[i][j] != null) {
                    double consumo = edificio[i][j].calcularConsumoTotal();
                    if (consumo < menor) {
                        menor = consumo;
                        serieMenor = edificio[i][j].getSerie();
                        pisoMenor = i;
                    }
                }
            }
        }
        
        if (serieMenor == null) {
            return null;
        }
        
        String[] resultado = new String[3];
        resultado[0] = serieMenor;
        resultado[1] = String.valueOf(pisoMenor);
        resultado[2] = String.valueOf(menor);
        return resultado;
    }
}