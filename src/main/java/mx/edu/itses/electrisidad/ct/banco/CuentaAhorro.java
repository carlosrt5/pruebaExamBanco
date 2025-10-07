/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electrisidad.ct.banco;


public class CuentaAhorro extends Cuenta {

   
    public CuentaAhorro(double apertura) {
        super(apertura);
    }

   
    public double invertir() {
        if (getMontoActual() > 0) {
            double ganancia = getMontoActual() * 0.10; // Calcula el 10
            setMontoActual(getMontoActual() + ganancia);
            System.out.println("Inversion  con un 10 de rendimiento.");
            return ganancia;
        } else {
            System.out.println("No se puede invertir con saldo Insuficiente.");
            return 0;
        }
    }
}