/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tareasemana11;

/**
 *
 * @author ASUS ROG STRIX
 */
public class Programa1_Busqueda2D {

 //metodo que busca un valor en la matriz y devuelve la posicion 
 //[fila, columna] o [-1,-1] si no se encuentra
    
    public static int [] buscar(int [][] matriz, int valor) {
    for (int i = 0; i < matriz.length; i++){
    for (int j = 0; j< matriz.length; j++){
    if (matriz[i][j] == valor ) {
    return new int[]{i,j}; // cuando encuentra valor en la  matriz
    }
    
    }
    
    } 
    return new int []{-1,-1}; // cuando no encuentra el valor en la matriz
    
    }
    
    public static void main(String[] args){
    // se declara la matriz
        
        int[][] matriz = {
        
        {23,46,8},
        {7,5,6},
        {54,56,21}
    
    };
        
        int valorBuscado = 8; // se declara el valor a buscar en la matriz
        // se llama al metodo de busqueda declarado al inicio
        int [] posicion = buscar(matriz, valorBuscado);
        
        //mostrar valor buscado
        
        if (posicion [0] != -1){
            System.out.println("Valor " + valorBuscado + " Encontrado en: [ " + posicion[0] + "," + posicion [1] + " ]" )  ;          
            
        } else {
        System.out.println("Valor " + valorBuscado + " no se encontro en la matriz");
        
        }
    
    }
    
}
