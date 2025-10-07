/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electrisidad.ct.banco;


public class TarjetaDebito extends Cuenta {

    
    public TarjetaDebito(double apertura) {
        super(apertura);
    }

   
    public void retirar(double cantidad) {
        if (cantidad > 0 && getMontoActual() >= cantidad) {
            setMontoActual(getMontoActual() - cantidad);
            System.out.println("Retiro exitoso de: " + cantidad);
        } else {
            System.out.println("Los Fondos no son suficientes para el retiro.");
        }
    }
}