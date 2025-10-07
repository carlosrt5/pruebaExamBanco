/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electrisidad.ct.banco;


public abstract class Cuenta {

    
    private double montoActual;

 
    public Cuenta(double apertura) {
        this.montoActual = apertura;
    }

    
    public double getMontoActual() {
        return montoActual;
    }

    protected void setMontoActual(double montoActual) {
        this.montoActual = montoActual;
    }

   
    public void depositar(double cantidad) {
        if (cantidad > 0) {
            this.montoActual += cantidad;
            System.out.println("Deposito exitoso de " + cantidad);
        } else {
            System.out.println("La cantidad  debe ser positiva.");
        }
    }

    // Método para mostrar el saldo actual de la cuenta
    public void mostrarSaldo() {
        System.out.println("El saldo actual es" + this.montoActual);
    }
}
