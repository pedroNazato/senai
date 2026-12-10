package trabalhoFinalGolle;

import java.util.Scanner;

public class ratatuileDois {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // MATRIZ DOS USUÁRIOS [senha, nome]
        String[][] usuarios = {
                {"1", "Bruno"},
                {"2", "Carlos"},
                {"3", "Geovane"},
                {"4", "Ari"},
                {"5", "Antonio"}
        };

        // VETOR DOS SALÁRIOS DE CADA USUÁRIO
        int[] saldos = {1000, 250, 3200, 80, 540};

        // NOTAS DISPONÍVEIS [valor, quantidade disponível]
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

            int entrada = -1;

            // LEITURA DA OPÇÃO INICIAL [0 = sair; 1 = login]
            int opcaoInicial = -1;

            while (opcaoInicial == -1) {
                System.out.print("Escolha a opção desejada: ");
                entrada = input.nextInt();
                input.nextLine(); // consome o '\n' que sobra do nextInt

                if (entrada == 0 || entrada == 1) {
                    opcaoInicial = entrada;
                } else {
                    System.out.println("Opção inválida! Digite 0 ou 1.");
                }
            }

            // ENCERRAR O SISTEMA
            if (opcaoInicial == 0) {
                System.out.println("Encerrando o sistema. Até logo!");
                sistemaAtivo = false;
            }

            // LOGIN [3 tentativas]
            else {
                int conta = -1;

                for (int tentativa = 1; tentativa <= 3 && conta == -1; tentativa++) {
                    System.out.print("NOME: ");
                    String nome = input.nextLine().trim();
                    System.out.print("SENHA: ");
                    String senha = input.nextLine().trim();

                    // [0] = senha, [1] = nome
                    for (int i = 0; i < usuarios.length && conta == -1; i++) {
                        if (usuarios[i][1].equals(nome) && usuarios[i][0].equals(senha)) {
                            conta = i;
                        }
                    }

                    if (conta != -1) {
                        System.out.println("Bem-vindo(a), " + usuarios[conta][1] + "!");
                    } else {
                        System.out.println("Código ou senha inválidos. Tentativa " + tentativa + " de 3.");
                    }
                }

                if (conta == -1) {
                    System.out.println("Número máximo de tentativas excedido.");
                }

                // DENTRO DA CONTA
                else {
                    boolean logado = true;

                    while (logado) {
                        System.out.println("\n======= Caixa Eletrônico =======");
                        System.out.println("1 - Consultar Saldo");
                        System.out.println("2 - Realizar Saque");
                        System.out.println("3 - Realizar Depósito");
                        System.out.println("4 - Sair");
                        System.out.println("===============================");

                        int opcao = -1;
                        while (opcao == -1) {
                            System.out.print("Escolha a opção desejada: ");
                            entrada = input.nextInt();

                            if (entrada >= 1 && entrada <= 4) {
                                opcao = entrada;
                            } else {
                                System.out.println("Opção inválida! Escolha entre 1 e 4.");
                            }
                        }

                        if (opcao == 1) {
                            // Consultar saldo
                            System.out.println("Seu saldo atual é " + saldos[conta] + " ratatouilles");
                        }

                        else if (opcao == 2) {
                            // Realizar saque
                            System.out.print("Digite o valor do saque: ");
                            int valorSaque = input.nextInt();

                            if (valorSaque <= 0) {
                                System.out.println("Valor inválido! Digite um número inteiro maior que zero.");
                            } else if (valorSaque > saldos[conta]) {
                                System.out.println("Saldo insuficiente para este saque.");
                            } else {
                                int restante = valorSaque;
                                int[] usadas = new int[notas.length];

                                // sistema de menor e maior nota
                                for (int i = 0; i < notas.length; i++) {
                                    int qtd = restante / notas[i][0];
                                    if (qtd > notas[i][1]) {
                                        qtd = notas[i][1];
                                    }
                                    usadas[i] = qtd;
                                    restante = restante - qtd * notas[i][0];
                                }

                                if (restante != 0) {
                                    System.out.println("Não é possível entregar este valor com as notas disponíveis no caixa.");
                                } else {
                                    saldos[conta] = saldos[conta] - valorSaque;
                                    System.out.println("Saque de " + valorSaque + " ratatouilles realizado com sucesso.");
                                    System.out.println("Notas entregues:");
                                    for (int i = 0; i < notas.length; i++) {
                                        notas[i][1] = notas[i][1] - usadas[i];
                                        if (usadas[i] > 0) {
                                            System.out.println(notas[i][0] + " ratatouilles: " + usadas[i]);
                                        }
                                    }
                                }
                            }
                        }

                        else if (opcao == 3) {
                            // Realizar depósito
                            entrada = 0;
                            while (entrada <= 0) {
                                System.out.print("Digite o valor do depósito: ");
                                entrada = input.nextInt();

                                if (entrada <= 0) {
                                    System.out.println("Valor inválido! Digite um número inteiro maior que zero.");
                                }
                            }

                            saldos[conta] += entrada;
                            System.out.println("Depósito de " + entrada + " ratatouilles realizado com sucesso.");
                            System.out.println("Seu novo saldo é " + saldos[conta] + " ratatouilles");

                        } else if (opcao == 4) {

                            System.out.println("Saindo do Caixa Eletrônico. Até logo!");
                            logado = false;
                        }
                    }
                }
            }
        }

        input.close();
    }
}