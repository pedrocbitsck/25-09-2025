package com.mycompany.aula_11;
public class Exercicio6 {
    public static void main(String[] args) {
        int[][] matrizA = {
            {5, 6, 7},
            {1, 2, 3},
            {9, 8, 4}
        };

        int[][] matrizB = {
            {1, 1, 1},
            {1, 1, 1},
            {1, 1, 1}
        };

        int[][] subtracao = new int[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                subtracao[i][j] = matrizA[i][j] - matrizB[i][j];
            }
        }

        System.out.println("Resultado da subtração (A - B):");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(subtracao[i][j] + " ");
            }
            System.out.println();
        }
    }
}