

//CREACION DE UNA MATRIZ 2 X 3, y la suma de todos los elementos
package com.mycompany.semana_10_arreglos;

public class Semana_10_arreglos {

    public static void main(String[] args) {
      
       double [][] matriz = {
       
           {1.4, 2.8, 5.6},
           {3.5, 7.1, 8.2},
       }; 
    double suma = 0.0;
    
    /*
    En el bucle externo se matriz.length (para recorrer filas), 
    y en el interno matriz[x].length (para recorrer las columnas 
    de esa fila en particular).
    */
    for (int x=0; x < matriz.length ; x++){
    
    for (int y=0; y < matriz[x].length ; y++)    
    {
    suma += matriz[x][y];
    }
    
    }
    System.out.println("La suma total es: "+suma);
    }
}
