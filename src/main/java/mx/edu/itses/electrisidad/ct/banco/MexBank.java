/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electrisidad.ct.banco;


public class MexBank {

    public static void main(String[] args) {
        
        System.out.println(" Operaciones con Tarjeta de Debito ");
        TarjetaDebito miDebito = new TarjetaDebito(1000.0);
        miDebito.mostrarSaldo();
        miDebito.depositar(700.0);
        miDebito.mostrarSaldo();
        miDebito.retirar(300.0);
        miDebito.mostrarSaldo();
        System.out.println("\n");

        System.out.println(" Operaciones con Cuenta de Ahorro");
        CuentaAhorro miAhorro = new CuentaAhorro(9000.0);
        miAhorro.mostrarSaldo();
        miAhorro.invertir();
        miAhorro.mostrarSaldo();
        System.out.println("\n");

       
    }
}
