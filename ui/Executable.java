package ui;

import model.Controller;
import java.util.Scanner;

public class Executable {
    public static void main(String[] args) {
        Controller control = new Controller();
        Scanner sc = new Scanner(System.in);
        int opcion;
        
        do {
            System.out.println("\n--- HOME ASSISTANT ---");
            System.out.println("1. Agregar dispositivo");
            System.out.println("2. Registrar evento");
            System.out.println("3. Actualizar consumo");
            System.out.println("4. Calcular consumo total");
            System.out.println("5. Dispositivo menor consumo");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();
        
    }while (opcion != 0);
} 
}