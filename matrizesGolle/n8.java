package matrizesGolle;

import java.util.Scanner;

public class n8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[][] matriz = new int[4][4];

        int numPares = 0;
        int quantPares = 0;
        double resto;
        int valor;

        for(int linha = 0; linha < matriz.length; linha++){
            for(int coluna = 0; coluna < matriz.length; coluna++){

                System.out.print("LINHA "+linha+" | COLUNA "+coluna+": ");
                valor = input.nextInt();
                matriz[linha][coluna] = valor;


                resto = valor % 2;

                if(resto == 0){
                    numPares++ ;
                }

                if(resto == 0){
                    System.out.println("| NÚMERO PAR: "+matriz[linha][coluna]);
                }

            }
            System.out.println();
        }

        System.out.println("|| QUANTIDADE DE PARES: "+quantPares);

    }
}
