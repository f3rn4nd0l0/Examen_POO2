/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electricidad.aflda.examenpoo2;

import Mexbank.CuentaAhorro;
import Mexbank.CuentaBase;
import Mexbank.CuentadeCredito;
import Mexbank.CuentadeDebito;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author ferlo
 */
public class Mexbank {

    public static void main(String[] args) {
        
        int option = 0;
        ArrayList <CuentaBase> cuenta = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        
        while (option != 4){
            System.out.println("Opcion 1: cuenta de credito");
            System.out.println("Opcion 2: cuenta de debito");
            System.out.println("Opcion 3: cuenta de ahorro");
            System.out.println("Opcion 4: Salir");
            
            try{
                option = sc.nextInt();
            }catch(Exception e){
                System.out.println("Error!, no es valido");
                sc.nextLine();
            }
            
            switch(option){
                
                case 1:
                    
            CuentadeCredito cc = new CuentadeCredito(20, 10);
            cc.depositar();
            cc.SumaInteres();
            cc.MostrarInfo();
            
            
            break;
            
                case 2: 
                    
            CuentadeDebito cd = new CuentadeDebito(10, 10); 
            cd.depositar();
            cd.Retirar(300);
            cd.MostrarInfo();
            
            
            break;
            
               case 3: 
            CuentaAhorro ca = new CuentaAhorro(10, 10);
            ca.depositar();
            ca.invertir();
            ca.MostrarInfo();
            
            
            break;
        
                case 4:
                    
                    System.out.println("Adios");
                    
                    break;
                    
                default:
                    System.out.println("Opción no valida");
            }
        }
        

    }
}
