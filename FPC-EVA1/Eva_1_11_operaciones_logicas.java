/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva_1_11_operaciones_logicas;

/**
 *
 * @author leona
 */
public class Eva_1_11_operaciones_logicas {

    public static void main(String[] args) {
        int radio = 5; //declaramos e inicializamos
        boolean resu;
        //operaciones logicas: comparaciones
        // verdarero o falso
        resu = radio > 0; //radio es mayor que cero? 
        System.out.println("radio (5) > 0 -->");
        System.out.println(resu);
        
        resu = radio < 0; //radio es menor que cero? 
        System.out.println("radio (5) < 0 -->");
        System.out.println(resu);
        
        resu = radio == 0; //radio es igual que cero? 
        System.out.println("radio (5) == 0 -->");
        System.out.println(resu);

    }
}
