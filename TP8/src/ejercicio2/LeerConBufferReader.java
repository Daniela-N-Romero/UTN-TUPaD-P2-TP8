/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
    
/**
 *
 * @author Dani
 */
public class LeerConBufferReader {
    
     public static void main(String[] args) {
      String ruta = "TP8\\src\\ejercicio2\\archivo.txt";
      lecturaConRecursos(ruta);
    }
    
     public static void lecturaConRecursos(String ruta) {
        
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            System.out.println("Leyendo archivo con BufferedReader y try-with-resources:");
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
            
        } catch (IOException e) {
            System.out.println("Error de lectura/escritura (I/O).");
            System.out.println("Mensaje: " + e.getMessage());
        }
    }
}