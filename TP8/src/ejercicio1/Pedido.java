/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;

import java.util.ArrayList;

/**
 *
 * @author Dani
 */
public class Pedido implements Pagable{
    //Clase Pedido: tiene una lista de productos, implementa Pagable y calcula el total del pedido. 
    private ArrayList<Producto> productos;
    private Cliente cliente; 
    private Estados estado;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.productos = new ArrayList<>();
        this.estado = Estados.PROCESANDO;
    }

    public ArrayList<Producto> getPedidos() {
        return productos;
    }
    
    public void agregarProducto(Producto p){
        productos.add(p);
    }
    
    @Override
    public double calcularTotal() {
        double total = 0.0;
        for (Producto p : productos){
            total += p.calcularTotal();
        }
        return total;
    }
    
    public void cambiarEstado(Estados nuevoEstado) {
        this.estado = nuevoEstado;
        cliente.notificarCambioEstado(nuevoEstado.toString());
    }
}
 