/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tareasemana11;
import java.util.Arrays;

/**
 *
 * @author ASUS ROG STRIX
 */
public class Programa2_Ordenacion2D {
 public static void main(String [] args ){
        // declaramos la matriz
        int [][] matriz = {
            {17,16,15},
            {12,14,13},
            {11,10,9}
        };
    
        // imprime la matriz original
        System.out.println("Matriz Original");
        for (int i = 0; i < 3; i++) // se escribe 3 por el número de filas.
            System.out.println(Arrays.toString(matriz[i]));
    
        // fila a ordenar (la tercera fila → índice 2)
        Arrays.sort(matriz[2]);
    
        // imprime matriz con fila ordenada
        System.out.println("\nMatriz con la tercera fila ordenada:");
        for (int i = 0; i < 3; i++) {
            System.out.println(Arrays.toString(matriz[i]));
        }
    }
    
}   

