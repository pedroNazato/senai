package matrizesGolle;

import java.util.Scanner;

public class n9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[][] matriz = new int[3][3];
        int valor = 0;
        double soma = 0;
        double div = 0;

        for(int linha = 0; linha < matriz.length; linha++){
            for(int coluna = 0; coluna < matriz.length; coluna++){
                System.out.print("LINHA "+linha+" | COLUNA "+coluna+": ");
                valor = input.nextInt();
                matriz[linha][coluna] = valor;

                soma += valor;
            }
        }

        div = soma / matriz.length;

        System.out.println("| MÉDIA: "+div);

    }
}
