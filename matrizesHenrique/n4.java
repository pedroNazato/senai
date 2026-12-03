package matrizesHenrique;

import java.util.Scanner;

public class n4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[][] matriz = {
                {210, 3, 399900},   //1
                {160, 3, 329900},   //2
                {240, 3, 369000},   //3
                {141, 2, 232000},   //4
                {300, 4, 539900},   //5
                {198, 4, 299900},   //6
                {153, 3, 314900},   //7
                {142, 3, 199000},   //8
                {138, 3, 212000},       //9
                {149, 3, 242500},   //10
                {194, 4, 240000},   //11
                {200, 3, 347000},   //12
                {189, 3, 330000},   //13
                {447, 5, 699900},   //14
                {126, 3, 259900}    //15
        };

        double sumHousePrice = 0;
        double div = 0;

        // media preço das casas
        for(int linha = 0; linha < matriz.length; linha++){
            for(int coluna = 2; coluna == 2; coluna--){
                sumHousePrice += matriz[linha][coluna];
            }
        }

        div = sumHousePrice/15;
        System.out.printf("MÉDIA DAS CASAS: R$%.2f%n", div);


        int menorCasa = 0;
        int linhaMenor = 0;
        int menor = matriz[0][0];
        int maior = matriz[0][0];

        // menor casa
        for(int linha = 0; linha < matriz.length; linha++){
            for(int coluna = 0; coluna == 0; coluna++){

                if(menor > matriz[linha][coluna]){
                    menor = matriz[linha][coluna];
                    linhaMenor = linha;
                }

            }
        }

        System.out.println("| PREÇO DA MENOR CASA: R$"+matriz[linhaMenor][2]);

        menor = matriz[0][1];
        maior = matriz[0][1];
        linhaMenor = 0;
        int linhaMaior = 0;

        // numero de quartos
        for(int linha = 0; linha < matriz.length; linha++){
            for(int coluna = 1; coluna == 1; coluna++){

                // menor quartos
                if(menor > matriz[linha][coluna]){
                    menor = matriz[linha][coluna];
                    linhaMenor = linha;
                }

                // maior quartos
                if(maior < matriz[linha][coluna]){
                    maior = matriz[linha][coluna];
                    linhaMaior = linha;
                }

            }
        }

        int diferenca = 0;

        diferenca = matriz[linhaMaior][2] - matriz[linhaMenor][2];
        System.out.println("DIFERENÇA DO TAMANHO ENTRE AS CASAS COM MAIOR E MENOR NUMERO DE QUARTOS: "+diferenca);

        double casasTrezentos = 0;
        double somaCasaTrezentos = 0;
        double divisao = 0;

        // d) média do tamanho das casas que custam +300k
        for(int linha = 0; linha < matriz.length; linha++){
            for(int coluna = 0; coluna == 0; coluna--){

                if(matriz[linha][2] >= 300000){
                    casasTrezentos++;
                    somaCasaTrezentos += matriz[linha][0];
                }

            }
        }

        divisao = somaCasaTrezentos/casasTrezentos;
        System.out.println("MÉDIA DO TAMANHO DAS CASAS QUE CUSTAM 300k OU MAIS: "+divisao);

    }   // MAIN
}
