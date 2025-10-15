/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mexbank;

/**
 *
 * @author ferlo
 */

//Clase abstracta
public abstract class CuentaBase {
    
    //variables y encapsulamiento
    protected double apertura;
    public double cantidad;
    protected double montoActual;
    
    
    public CuentaBase(double apertura, double cantidad){
        this.apertura = apertura;
        this.cantidad = cantidad;
    }
    
    public void depositar(){
        this.montoActual += this.apertura + this.cantidad;
    }
    

    
    public void MostrarInfo(){
        System.out.println("Tu monto actual es de: " + this.montoActual);
    }
    
}
