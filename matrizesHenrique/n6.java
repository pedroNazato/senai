package matrizesHenrique;

public class n6 {
    public static void main(String[] args) {
        int n = 4;

        // A) Quadrado cheio: todas as posições têm asterisco
        String[][] a = new String[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = "* ";
            }
        }
        System.out.println(" A) ");
        imprimir(a);

        // B) Quadrado vazio: asterisco só na borda
        String[][] b = new String[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 || i == n - 1 || j == 0 || j == n - 1) {
                    b[i][j] = "* ";
                } else {
                    b[i][j] = "  ";
                }
            }
        }
        System.out.println("\n B) ");
        imprimir(b);

        // C) Triângulo: a linha i tem i+1 asteriscos
        String[][] c = new String[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (j <= i) {
                    c[i][j] = "* ";
                } else {
                    c[i][j] = "  ";
                }
            }
        }
        System.out.println("\n C) ");
        imprimir(c);
    }

    // Imprime uma matriz de Strings, linha por linha
    public static void imprimir(String[][] m) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.print(m[i][j]);
            }
            System.out.println();
        }
    }
}
