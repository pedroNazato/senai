package trabalhoFinalGolle;
import java.util.Scanner;
public class ratatuile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        // MATRIZ DOS USUÁRIOS: [nome, senha, nome]
        String[][] usuarios = {
                {"Bruno", "1", "Bruno"},
                {"Carlos", "2", "Carlos"},
                {"Alvina", "3", "Alvina"},
                {"Geovane", "4", "Geovane"},
                {"Jucemara", "5", "Jucemara"}
        };



        // SALDO DE CADA USUÁRIO | Bruno = 1000; Carlos = 250...
        int[] saldos = {1000, 250, 3200, 80, 540};



        // MATRIZ DAS NOTAS DISPONÍVEIS NO CAIXA: [nota, quantidade disponível]
        int[][] notas = {
                {100, 40},
                {50, 40},
                {20, 30},
                {10, 30},
                {5, 15},
                {2, 15}
        };



        boolean sistemaAtivo = true;

        while (sistemaAtivo) {
            System.out.println("\n======= Caixa Eletrônico =======");
            System.out.println("1 - Entrar na conta");
            System.out.println("0 - Encerrar o sistema");
            System.out.println("===============================");

            // LEITURA DA OPÇÃO INICIAL [ 0 = sair; 1 = login]
            int opcaoInicial = -1;

            // VERIFICAÇÃO SE É DIFERENTE DE 0 OU 1
            while (opcaoInicial == -1) {
                System.out.print("Escolha a opção desejada: ");
                String entrada = sc.nextLine().trim();// '.trim()' elimina os espaços vazios antes e após o conteúdo

                int n = -1;

                try {
                    n = Integer.parseInt(entrada);  // transforma o numero da 'string entrada' em integer
                }

                catch (NumberFormatException e) {   // se 'entrada' so tiver letra, n é definido como -1
                    n = -1;
                }

                // SE O NUMERO INFORMADO FOR 0 OU 1, ELE PARTE PARA A PROXIMA ETAPA DE CADA UM
                if (n == 0 || n == 1) {
                    opcaoInicial = n;
                } else {
                    System.out.println("Opção inválida! Digite 0 ou 1.");
                }

            }   // FIM WHILE


            // SE n = 0
            if (opcaoInicial == 0) {
                sistemaAtivo = false;
                System.out.println("Encerrando o sistema. Até logo!");
            }

            else {

                // AUTENTICAÇÃO DE 3 TENTATIVAS

                int conta = -1;

                for (int tentativa = 1; tentativa <= 3 && conta == -1; tentativa++) {
                    System.out.print("NOME: ");
                    String nome = sc.nextLine().trim();
                    System.out.print("SENHA: ");
                    String senha = sc.nextLine().trim();

                    for (int i = 0; i < usuarios.length && conta == -1; i++) {
                        if (usuarios[i][0].equals(nome) && usuarios[i][1].equals(senha)) {
                            conta = i;
                        }
                    }

                    if (conta != -1) {
                        System.out.println("Bem-vindo(a), " + usuarios[conta][2] + "!");
                    } else {
                        System.out.println("Código ou senha inválidos. Tentativa " + tentativa + " de 3.");
                    }
                }

                if (conta == -1) {
                    System.out.println("Número máximo de tentativas excedido.");
                }

                else {
                    // DENTRO DA CONTA
                    boolean logado = true;

                    while (logado) {
                        System.out.println("\n======= Caixa Eletrônico =======");
                        System.out.println("1 - Consultar Saldo");
                        System.out.println("2 - Realizar Saque");
                        System.out.println("3 - Realizar Depósito");
                        System.out.println("4 - Sair");
                        System.out.println("===============================");

                        // LEITURA DOS PRÓXIMOS PASSOS, JÁ DENTRO DO MENU
                        int opcao = -1;
                        while (opcao == -1) {
                            System.out.print("Escolha a opção desejada: ");
                            String entrada = sc.nextLine().trim();
                            int n = -1;

                            try {
                                n = Integer.parseInt(entrada);
                            }
                            catch (NumberFormatException e) {
                                n = -1;
                            }
                            if (n >= 1 && n <= 4) {
                                opcao = n;
                            } else {
                                System.out.println("Opção inválida! Escolha entre 1 e 4.");
                            }
                        }


                        // FUNÇÕES DE CADA ESCOLHA
                        if (opcao == 1) {
                            // Consultar saldo
                            System.out.println("Seu saldo atual é " + saldos[conta] + " ratatouilles");
                        } else if (opcao == 2) {
                            // Realizar saque: leitura validada do valor (inteiro > 0)
                            int valor = 0;
                            while (valor <= 0) {
                                System.out.print("Digite o valor do saque: ");
                                String entrada = sc.nextLine().trim();
                                try {
                                    valor = Integer.parseInt(entrada);
                                } catch (NumberFormatException e) {
                                    valor = 0;
                                }
                                if (valor <= 0) {
                                    System.out.println("Valor inválido! Digite um número inteiro maior que zero.");
                                }
                            }

                            if (valor > saldos[conta]) {
                                System.out.println("Saldo insuficiente para este saque.");
                            } else {
                                // Calcula o menor número de notas, respeitando o estoque
                                int[] usadas = new int[notas.length];
                                int restante = valor;

                                for (int i = 0; i < notas.length; i++) {
                                    int qtd = restante / notas[i][0];
                                    if (qtd > notas[i][1]) {
                                        qtd = notas[i][1];
                                    }
                                    usadas[i] = qtd;
                                    restante -= qtd * notas[i][0];
                                }

                                if (restante != 0) {
                                    System.out.println("Não é possível entregar este valor com as notas disponíveis no caixa.");
                                } else {
                                    // Efetiva o saque. Debita o saldo e retira as notas do caixa
                                    saldos[conta] -= valor;
                                    System.out.println("Saque de " + valor + " ratatouilles realizado com sucesso.");
                                    System.out.println("Notas entregues:");
                                    for (int i = 0; i < notas.length; i++) {
                                        notas[i][1] -= usadas[i];
                                        if (usadas[i] > 0) {
                                            System.out.println(notas[i][0] + " ratatouilles: " + usadas[i]);
                                        }
                                    }
                                }
                            }

                        } else if (opcao == 3) {
                            // Realizar depósito: leitura validada do valor (inteiro > 0)
                            int valor = 0;
                            while (valor <= 0) {
                                System.out.print("Digite o valor do depósito: ");
                                String entrada = sc.nextLine().trim();
                                try {
                                    valor = Integer.parseInt(entrada);
                                } catch (NumberFormatException e) {
                                    valor = 0;
                                }
                                if (valor <= 0) {
                                    System.out.println("Valor inválido! Digite um número inteiro maior que zero.");
                                }
                            }

                            saldos[conta] += valor;
                            System.out.println("Depósito de " + valor + " ratatouilles realizado com sucesso.");
                            System.out.println("Seu novo saldo é " + saldos[conta] + " ratatouilles");

                        } else if (opcao == 4) {
                            // Sai da conta (volta para a tela inicial, o sistema continua ativo)
                            System.out.println("Saindo do Caixa Eletrônico. Até logo!");
                            logado = false;
                        }
                    }
                }
            }
        }

    }   // MAIN
}
