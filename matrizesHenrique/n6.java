package matrizesHenrique;

import java.util.Scanner;

public class n6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[][] primeiro = {
                {"* ","* ","* ","* "},
                {"* ","* ","* ","* "},
                {"* ","* ","* ","* "},
                {"* ","* ","* ","* "},
        };

        System.out.println(" A) ");

        for(int i = 0; i < primeiro.length; i++){
            for(int l = -1; l == -1; l++){
                System.out.println(primeiro[i][0]+" "+primeiro[i][0]+" "+primeiro[i][0]+" "+primeiro[i][0]);
            }
        }

        System.out.println("\n B) ");

        String[][] segundo = {
                {"* "},
        };



        for(int i = 0; i == 0; i++){
            System.out.print(" "+segundo[0][0]+"\n "+segundo[0][0]+"\n "+segundo[0][0]+"\n "+segundo[0][0]);
        }




    }
}
