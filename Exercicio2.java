package com.mycompany.aula_11;

public class Exercicio2 {
    public static void main(String[] args) {
        int[][] matriz = {
            {1,0,0},
            {0,1,0},
            {0,0,1}
        };
      boolean identidade = true;
      
      for(int i = 0; i < 3; i++){
          for(int j = 0; i < 3; j++){
              if (i == j && matriz[i][j] != 1){
                  identidade = false;
              }
          }
      }
        if (identidade) {
            System.out.println("É matriz identidade.");
        } else {
            System.out.println("Não é matriz identidade.");
        }
    }
}
