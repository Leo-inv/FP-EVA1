/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva_1_14_descuento;

import java.util.Scanner;

/**
 *
 * @author leona
 */
public class Eva_1_14_descuento {

    public static void main(String[] args) {
        double montoVenta, montoPagar;
        Scanner captu = new Scanner(System.in);
        System.out.println("Monto de la compra");
        montoVenta = captu.nextDouble();
        if(montoVenta > 1000){
            montoPagar = montoVenta * 0.85;
            System.out.println("debes pagar:");
            System.out.println("monto de la compra:");
            System.out.println(montoPagar);
        }
    }
}
