/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;

/**
 *
 * @author Dani
 */
public class Cliente implements Notificable{

    @Override
    public void notificarCambioEstado(String nuevoEstado) {
        System.out.println("El pedido tiene el nuevo estado de "+ nuevoEstado);
    }
    
}
