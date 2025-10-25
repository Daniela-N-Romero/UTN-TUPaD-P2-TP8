/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio2;

import java.util.Scanner;

/**
 *
 * @author Dani
 */
public class Division {

    public static void main(String[] args) {
        
            System.out.println("1. División segura: ");
            Scanner scanner = new Scanner(System.in);
            System.out.print("numerador: ");
            int a = scanner.nextInt();
            System.out.print("divisor (denominador): ");
            int b = scanner.nextInt();
            
            divisionSegura(a,b);
    }
    
    public static void divisionSegura(int a, int b) {

            try {
                int resultado = a / b;
                System.out.println("Resultado: " + resultado);
            } catch (ArithmeticException e) {
                System.out.println("¡Error! No se puede dividir por cero.");
            }
        }
    
}
