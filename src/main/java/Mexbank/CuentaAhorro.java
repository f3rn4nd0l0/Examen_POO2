/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mexbank;

/**
 *
 * @author ferlo
 */
//herencia
public class CuentaAhorro extends CuentaBase{
    
    public CuentaAhorro(double apertura, double cantidad){
    super(apertura, cantidad);
    }
    
    @Override
    public void depositar(){
        this.montoActual = apertura + cantidad;
        System.out.println("Ahora tienes " + this.montoActual);

    }
    
    public void invertir(){
        this.montoActual = this.montoActual + (this.montoActual * 0.10); 
    }

    
    @Override
    public void MostrarInfo(){
    super.MostrarInfo();
}
    
}
