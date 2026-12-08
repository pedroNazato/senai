package matrizesHenrique;

import java.util.Scanner;

public class n7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int [][] matriz = {
                {1, 2, 3},
                {1, 2, 3},
                {1, 2, 3},
                {1, 2, 3},
                {1, 2, 3},
        };

        int linha = 0;
        int coluna = 0;
        int contador = 0;

        for(int l = 0; l < 3; l++){
            for(int c = 0; c < 5; c++){

                if(matriz[contador] == matriz[c]){
                    System.out.println("NÚMERO REPETIDO | LINHA "+linha+" | COLUNA "+coluna+" | VALOR: "+matriz[l][c]);
                }

            }
            linha++;
            contador++;
        }








    }
}
