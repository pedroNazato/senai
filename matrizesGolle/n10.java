package matrizesGolle;

import java.util.Scanner;

public class n10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[][] matrizUm = new int[2][2];
        int[][] matrizDois = new int[2][2];

        int valor = 0;

        // MATRIZ 1
        for(int linha = 0; linha < matrizUm.length; linha++){
            for(int coluna = 0; coluna < matrizUm.length; coluna++){

                System.out.print("LINHA "+linha+" | COLUNA "+coluna+": ");
                valor = input.nextInt();
                matrizUm[linha][coluna] =  valor;

            }
        }

        System.out.println("\nMATRIZ DOIS\n");

        // MATRIZ 2
        for(int linha = 0; linha < matrizDois.length; linha++){
            for(int coluna = 0; coluna < matrizDois.length; coluna++){

                System.out.print("LINHA "+linha+" | COLUNA "+coluna+": ");
                valor = input.nextInt();
                matrizDois[linha][coluna] =  valor;

            }
        }

        int igual = 0;

        // COMPARAÇÃO
        for(int linha = 0; linha < matrizDois.length; linha++){
            for(int coluna = 0; coluna < matrizDois.length; coluna++){

                if(matrizUm[linha][coluna] == matrizDois[linha][coluna]){
                    igual++;
                }
            }
        }

        if(igual == 4){
            System.out.println("\n| SÃO IGUAIS");
        }   else {
            System.out.println("\n| HÁ, AO MENOS, UM ELEMENTO DIFERENTE");
        }


    }   // main
}
