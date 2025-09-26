package com.mycompany.aula_11;

import java.util.Scanner;

public class Execicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
    };
        System.out.println("Digite um numero escalar: ");
        int escalar = sc.nextInt();
        System.out.println("Matriz multiplicada por "+escalar+":");
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                matriz[i][j]*= escalar;
                System.out.print(matriz[i][j]+" ");
            }
            System.out.println();
        }
        sc.close();
    }
    
}
