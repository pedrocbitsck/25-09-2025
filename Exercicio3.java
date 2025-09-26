package com.mycompany.aula_11;
public class Exercicio3 {
    public static void main(String[] args) {
        int[][] matriz ={
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        int[][] transposta = new int[3][3];
        
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                transposta[j][i] = matriz[i][j];
            }
        }
        System.out.println("Matriz transporta.");
        for(int i = 0;i < 3; i++){
            for(int j = 0;j < 3; j++){
                System.out.print(transposta[i][j]+" ");
            }
        }
            System.out.println();
    }
    
}
