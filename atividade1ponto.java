package com.mycompany.aplicacoesbackend;
import java.util.Scanner;
class CartaoCredito {
    double limite;
    double limiteDisponivel;

    public CartaoCredito(double limite) { // Construtor
        this.limite = limite;
        this.limiteDisponivel = limite;
    }
    public double mostrarLimite() {
        return limite;
    }
    public double mostrarLimiteDisponivel() {
        return limiteDisponivel;
    }
    public void comprar(double valor) {
        if (valor <= limiteDisponivel) {
        limiteDisponivel -= valor;
        System.out.println("Compra realizada!");
        } else {
        System.out.println("Limite insuficiente!");}
  }
}

class Conta {
    double saldo;
    
    public Conta(double saldoInicial) { // Construtor
        this.saldo = saldoInicial;}

    public double mostrarSaldo() {
        return saldo;}

    public void depositar(double valor) {
        if (valor > 0) {
        saldo += valor;
        System.out.println("Deposito realizado!");
     }
    }

    public void sacar(double valor) {
       if (valor <= saldo) {
       saldo -= valor;
       System.out.println("Saque realizado!");
       }else {
       System.out.println("Saldo insuficiente!");
    }
  }
    public double saldoDisponivel() {
    return saldo;
 }
}

class Cliente {
    String nome;
    Conta conta;
    CartaoCredito cartao;

    public Cliente(String nome, double saldoInicial, double limiteCartao) {
        this.nome = nome;
        this.conta = new Conta(saldoInicial);
        this.cartao = new CartaoCredito(limiteCartao);
    }

    public String mostrarNome() {
    return nome;
    }

    public Conta mostrarConta() {
    return conta;
    }

    public CartaoCredito mostrarCartao() {
    return cartao;
    }
}

class Agencia {
    private String nome;
    private Cliente[] clientes = new Cliente[2];

    public Agencia(String nome) { // Construtor
    this.nome = nome;
    }

    public void adicionarCliente(Cliente cliente, int index) {
    clientes[index] = cliente;
    }

    public Cliente mostrarCliente(int index) {
    return clientes[index];
    }

    public String mostrarNome() {
        return nome;
 }
}
public class atividade1ponto {
    public static void main(String[] args) {
    Scanner leitor = new Scanner(System.in);

    Agencia ag1 = new Agencia("Agencia 1");
    Agencia ag2 = new Agencia("Agencia 2");

    ag1.adicionarCliente(new Cliente("Arthur", 1000, 2000), 0);
    ag1.adicionarCliente(new Cliente("Joao", 500, 1500), 1);

    ag2.adicionarCliente(new Cliente("Maria", 800, 1800), 0);
    ag2.adicionarCliente(new Cliente("Ana", 1200, 2500), 1);

    System.out.println("Escolha a agencia (1 ou 2): ");
    int agEscolhida = leitor.nextInt();

    Agencia agencia = (agEscolhida == 1) ? ag1 : ag2;

        System.out.println("Escolha o cliente (0 ou 1): ");
        int clienteIndex = leitor.nextInt();

        Cliente cliente = agencia.mostrarCliente(clienteIndex);

        int opcao;

        do {
            System.out.println("\n------------ CAIXA 24 HORAS -------------");
            System.out.println("Cliente: " + cliente.mostrarNome());

            System.out.println("1 - Ver saldo");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Saldo disponivel");
            System.out.println("5 - Compra no cartao");
            System.out.println("6 - Limite disponivel");
            System.out.println("7 - Limite total");
            System.out.println("8 - Sair");

            opcao = leitor.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Saldo: " + cliente.mostrarConta().mostrarSaldo());
                    break;

                case 2:
                    System.out.print("Valor: ");
                    cliente.mostrarConta().depositar(leitor.nextDouble());
                    break;

                case 3:
                    System.out.print("Valor: ");
                    cliente.mostrarConta().sacar(leitor.nextDouble());
                    break;

                case 4:
                    System.out.println("Saldo disponivel: " + cliente.mostrarConta().saldoDisponivel());
                    break;

                case 5:
                    System.out.print("Valor da compra: ");
                    cliente.mostrarCartao().comprar(leitor.nextDouble());
                    break;

                case 6:
                    System.out.println("Limite disponivel: " + cliente.mostrarCartao().mostrarLimiteDisponivel());
                    break;

                case 7:
                    System.out.println("Limite total: " + cliente.mostrarCartao().mostrarLimite());
                    break;

                case 8:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opçao invalida!");
            }

        } while (opcao != 8);

        leitor.close();
    }
}
