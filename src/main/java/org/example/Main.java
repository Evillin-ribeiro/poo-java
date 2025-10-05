package org.example;

import org.example.dominio.Dolar;
import org.example.dominio.Euro;
import org.example.dominio.Moeda;
import org.example.dominio.Real;
import org.example.servico.Cofrinho;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cofrinho cofrinho = new Cofrinho();

        int opcao;

        do {
            System.out.println("\n=== Menu Cofrinho ===");
            System.out.println("1 - Adicionar moeda");
            System.out.println("2 - Remover moeda");
            System.out.println("3 - Listar moedas");
            System.out.println("4 - Calcular total em reais");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Escolha a moeda: 1-Real | 2-Dólar | 3-Euro");
                    int tipo = sc.nextInt();
                    System.out.println("Digite o valor: ");
                    double valor = sc.nextDouble();

                    Moeda moeda = null;
                    if (tipo == 1) moeda = new Real(valor);
                    else if (tipo == 2) moeda = new Dolar(valor);
                    else if (tipo == 3) moeda = new Euro(valor);
                    else {
                        System.out.println("Opção inválida!");
                        break;
                    }

                    cofrinho.adicionar(moeda);
                    System.out.println("Moeda adicionada!");
                    break;
                case 2:
                    System.out.println("Escolha a moeda: 1-Real | 2-Dólar | 3-Euro");
                    int tipo2 = sc.nextInt();
                    System.out.println("Digite o valor: ");
                    double valor2 = sc.nextDouble();

                    String tipoMoeda = "";
                    switch (tipo2) {
                        case 1 -> tipoMoeda = "Real";
                        case 2 -> tipoMoeda = "Dolar";
                        case 3 -> tipoMoeda = "Euro";
                        default -> {
                            System.out.println("Tipo inválido!");
                            break;
                        }
                    }
                    cofrinho.remover(tipoMoeda, valor2);
                    break;
                case 3:
                    cofrinho.listagemMoedas();
                    break;
                case 4:
                    Double valorConvertido = cofrinho.totalConvertido();
                    System.out.println("O total convertido para real: " + valorConvertido);
                    break;
                case 5:
                    System.out.println("Final do programa");
                    System.exit(0);
            }

        } while (opcao != 0);
    }
}