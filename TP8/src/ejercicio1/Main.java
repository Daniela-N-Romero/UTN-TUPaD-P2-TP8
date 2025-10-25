/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;

/**
 *
 * @author Dani
 */
public class Main {
    public static void main(String[] args) {
        // 1. CÓDIGO DE PRUEBA ANTERIOR (SETUP)
        Cliente miCliente = new Cliente();
        Producto teclado = new Producto("Teclado Mecánico", 95.50);
        Producto monitor = new Producto("Monitor Curvo", 350.00);

        Pedido miPedido = new Pedido(miCliente);
        miPedido.agregarProducto(teclado);
        miPedido.agregarProducto(monitor);

        double totalPedido = miPedido.calcularTotal(); // Total: $445.50
        
        System.out.println("Total del Pedido: $" + totalPedido); 
        
        // 2. PRUEBA DE NOTIFICACION
        miPedido.cambiarEstado(Estados.EN_PREPARACION);
        
        // 3. PRUEBA DE MEDIOS DE PAGO (NUEVO CÓDIGO)
        
        System.out.println("\n--- PRUEBA DE MEDIOS DE PAGO ---");

        // a) Probar TarjetaCredito (implementa Pago)
        System.out.println("Intentando pago con Tarjeta de Crédito:");
        TarjetaCredito tc = new TarjetaCredito();
        tc.procesarPago(totalPedido); 
        
        System.out.println("\nIntentando pago con PayPal (con Descuento):");
        
        // b) Probar PayPal (implementa PagoConDescuento)
        Paypal pp = new Paypal();
        
        // El Pedido puede querer ver el descuento antes de pagar
        pp.aplicarDescuento(totalPedido);
        
        // Luego, procesamos el pago con PayPal (que aplica el descuento internamente)
        pp.procesarPago(totalPedido); 
    }
}
