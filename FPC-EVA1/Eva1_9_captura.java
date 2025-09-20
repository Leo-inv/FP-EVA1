/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva1_9_captura;

import java.util.Scanner;

/**
 *
 * @author leo
 */
public class Eva1_9_captura {

            

    

    public static void main(String[] args) {
        String nombre;
        int edad;
        double promedio;

        System.out.println("introduce tu nombre completo");
        //captura de datos:
        Scanner input = new Scanner(System.in);//crea el Scanner
        nombre = input.nextLine();//captura texto (nextline())
        System.out.println("introduce tu edad");
        edad = input.nextInt();
        System.out.println("captura tu promedio de bachi 10");
        promedio= input.nextDouble();
        System.out.print("el nombre capturado es: ");
        System.out.println(nombre);
        System.out.println("la edad es. ");
        System.out.println(edad);
        System.out.println("el promedio es: ");
        System.out.println(promedio);
    }
}

    

