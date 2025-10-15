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
public class CuentadeDebito extends CuentaBase{
    
    public CuentadeDebito(double apertura, double cantidad){
        super(apertura, cantidad);
    }
    
    @Override
        public void depositar(){
        this.montoActual = apertura + cantidad;
        
    }
        
        public void Retirar(double retiro){
            if(retiro <= montoActual){
                this.montoActual -= retiro;  
        }else{
            System.out.println("Fondos insuficientes");
        }
            
}
        
    @Override
        public void MostrarInfo(){
            super.MostrarInfo();
        }
}







