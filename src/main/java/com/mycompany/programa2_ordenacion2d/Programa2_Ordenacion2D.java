/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.programa2_ordenacion2d;

/**
 *
 * @author MAU PALACIOS
 */
public class Programa2_Ordenacion2D {

/**
 *
 * @author MAU PALACIOS
 */
    
    public static void main(String[] args) {
   
        int[][] matriz = {
            {8, 3, 12},
            {5, 9, 1},
            {7, 4, 6}
        };
        
        int filaAOrdenar = 1;
        
        System.out.println("Matriz original:");
        mostrarMatriz(matriz);
        
        ordenarFila(matriz, filaAOrdenar);
        System.out.println("\nMatriz con la fila " + filaAOrdenar + " ordenada:");
        mostrarMatriz(matriz);
    }
    
    public static void ordenarFila(int[][] matriz, int fila) {
        if (fila < 0 || fila >= matriz.length) {
            System.out.println("Fila inválida");
            return;
        }
        
        for (int i = 0; i < matriz[fila].length - 1; i++) {
            for (int j = 0; j < matriz[fila].length - i - 1; j++) {
                if (matriz[fila][j] > matriz[fila][j + 1]) {

                    int temp = matriz[fila][j];
                    matriz[fila][j] = matriz[fila][j + 1];
                    matriz[fila][j + 1] = temp;
                }
            }
        }
        
    }
    
    public static void mostrarMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
