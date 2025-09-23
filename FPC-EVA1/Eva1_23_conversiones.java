/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva1_23_conversiones;

/**
 *
 * @author leona
 */
public class Eva1_23_conversiones {

    public static void main(String[] args) {
        int temp;
        double tempDecimal;
        tempDecimal = 24.5;
        temp = (int)tempDecimal;
        System.out.println(temp);
        
        String cade, mensaje;
        mensaje = "la temperatura es";
        cade = mensaje + temp;//concatenacion
        System.out.println(cade);
        
        
        
    }
}
