/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tareasemana12jeffersonguaman;

import java.util.Scanner;

/**
 *
 * @author USER
 */
public class Tareasemana12JeffersonGuaman {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner sc = new Scanner (System.in);
       int [][] Butacas = new int [3][4];
       System.out.println("ingrese filas");
       int fila = sc. nextInt();
       System.out.println("ingrese columna");
       int columna = sc. nextInt();
       System.out.println("butacas ocupadas");
       Butacas[fila][columna]=1;
       for(int i = 0 ; i <3; i ++){
       for(int j = 0; j < 4; j++){
           System.out.println(Butacas[i][j]+" ");
           
       }
       System.out.println();
       }
       
       
       
    }
    
}
