´¿/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva_1_12_calificaciones;

import java.util.Scanner;



/**
 *
 * @author leona
 */


public class eva_1_12_if {
    public static void main(String[] args) { 
        int calificacion;
        
        Scanner input = new Scanner(System.in);
        System.out.println("introduce tu calificacion");
        calificacion = input.nextInt();
        
        if(calificacion >= 70) {
            System.out.println("acreditado");
            
        }else{
            System.out.println("no acreditaste");
        }
        
        
        
        
        }
    }




    