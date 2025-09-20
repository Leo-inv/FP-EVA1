/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva_1_18_acceso;

import java.util.Scanner;

/**
 *
 * @author leona
 */
public class Eva_1_18_acceso {
    final static String USUARIO = "leo";
    final static String PWD = "1234";

    public static void main(String[] args) {
        String usu, contraseña; 
        Scanner captu = new Scanner (System.in);
        System.out.println("*******BIENVENIDO*******");
        System.out.println("sistema de venta NFL");
        System.out.println("usuario: ");
        usu = input.nextLine();
        System.out.println("contraseña: "); 
        contraseña = input.nextLine();
        
        if(usu.equals(USUARIO)){
            if(contraseña.equals(PWD)){
                System.out.println("acceso concedido");
            }else{
                System.out.println("acceso denegado");
            }
                
            }else{
                    System.out.println("acceso denegado");
            }
        }
        
                }
    
    

