package com.mycompany.aula_11;

public class Exercicio1 {
    public static void main(String[] args) {
        int[][] matriz = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        
        int soma = 0;
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                soma += matriz[i][j];
            }
        }
        
        System.out.println("Soma dos elementos = "+soma);
        
    }
}
