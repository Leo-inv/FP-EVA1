/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva1_10_captura;

import java.util.Scanner;

/**
 *
 * @author leo
 */
public class Eva1_10_captura {

    public static void main(String[] args) {
        //velocidad= distancia / tiempo
        //m / s
        //declaracion:
        double velocidad, distancia, tiempo;
        Scanner captu = new Scanner (System.in);//declarar Scanner 
        System.out.println("introduce la distancia: ");
        distancia = captu.nextDouble();
        System.out.println("introduce el tiempo: ");
        tiempo = captu.nextDouble();
        //calcula:
        velocidad = distancia / tiempo;
        System.out.println("la velocidad: ");
        System.out.println(velocidad);
        System.out.println("m / s");
        
        
    }
}
