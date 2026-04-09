
package com.mycompany.aplicacoesbackend;
import java.util.Scanner; // Importa a classe Scanner para entrada de dados
import java.util.concurrent.TimeUnit; // Importa para simular tempo de esperado

public class caixaeletronico {
    
    static double saldo = 1000.0; // Saldo inicial da conta
    static String senhaCorreta = "1234"; // Senha cadastrada

    public static void main(String[] args) { // Método principal do programa
        Scanner leitor = new Scanner(System.in); // Cria objeto para ler entrada do usuário

        if (autenticar(leitor)) { // Verifica se a autenticação foi bem-sucedida
            menu(leitor); // Se sim, inicia o menu
        } else {
            System.out.println("Acesso negado!"); // Caso senha esteja errada
        }

        leitor.close(); // Fecha o Scanner (boa prática)
    }

    public static boolean autenticar(Scanner leitor) { // Método de autenticação
        System.out.print("Digite sua senha: "); // Solicita a senha
        String senha = leitor.nextLine(); // Lê a senha digitada

        if (senha.equals(senhaCorreta)) { // Compara a senha digitada com a correta
            return true; // Retorna verdadeiro se estiver correta
        } else {
            System.out.println("Senha incorreta!"); // Mensagem de erro
            return false; // Retorna falso se estiver errada
        }
    }

    public static void verSaldo() { // Método para exibir saldo
        System.out.printf("Seu saldo é: R$ %.2f\n", saldo); // Mostra o saldo formatado
    }

    public static void depositar(Scanner leitor) { // Método para depósito
        System.out.print("Digite o valor para depósito: "); // Solicita valor
        double valor = leitor.nextDouble(); // Lê o valor digitado

        if (valor > 0) { // Verifica se é válido
            saldo += valor; // Soma ao saldo
            System.out.println("Depósito realizado com sucesso!"); // Confirma
        } else {
            System.out.println("Valor inválido!"); // Caso inválido
        }
    }

    public static void sacar(Scanner leitor) { // Método para saque
        System.out.print("Digite o valor para saque: "); // Solicita valor
        double valor = leitor.nextDouble(); // Lê o valor

        if (valor <= saldo) { // Verifica se há saldo suficiente
            saldo -= valor; // Subtrai do saldo
            System.out.println("Saque realizado com sucesso!"); // Confirma
        } else {
            System.out.println("Saldo insuficiente!"); // Caso não tenha saldo
        }
    }

    public static void menu(Scanner leitor) { // Método do menu principal
        int opcao; // Variável para armazenar a escolha

        do { // Loop que executa pelo menos uma vez
            System.out.println("\n===== CAIXA ELETRÔNICO ====="); // Título
            System.out.println("1 - Ver saldo"); // Opção 1
            System.out.println("2 - Depositar"); // Opção 2
            System.out.println("3 - Sacar"); // Opção 3
            System.out.println("4 - Sair"); // Opção 4
            System.out.print("Escolha uma opção: "); // Solicita opção

            opcao = leitor.nextInt(); // Lê a opção escolhida

            switch (opcao) { // Estrutura de decisão
                case 1:
                    verSaldo(); // Chama função de saldo
                    break;
                case 2:
                    depositar(leitor); // Chama função de depósito
                    break;
                case 3:
                    sacar(leitor); // Chama função de saque
                    break;
                case 4:
                    System.out.println("Saindo..."); // Mensagem de saída
                    break;
                default:
                    System.out.println("Opção inválida!"); // Caso inválido
            }

            try {
                TimeUnit.SECONDS.sleep(1); // Pausa de 1 segundo (simula sistema)
            } catch (InterruptedException e) {
                e.printStackTrace(); // Trata possível erro
            }

        } while (opcao != 4); // Continua até escolher sair
    }
}
    

