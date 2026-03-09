package org.example;

import java.util.Scanner;

class SenhaFracaException extends Exception {
    public SenhaFracaException(String mensagem) {
        super(mensagem);
    }
}

public class TodosExercicios {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Exercício 1 (Divisão com tratamento)");
            System.out.println("2 - Exercício 2 (Calcular Média)");
            System.out.println("3 - Exercício 3 (Validar Senha)");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            switch(opcao) {
                case 1:
                    exercicio1();
                    break;
                case 2:
                    exercicio2();
                    break;
                case 3:
                    exercicio3();
                    break;
                case 0:
                    System.out.println("Até mais!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while(opcao != 0);

        scanner.close();
    }

    // Exercício 1
    public static void exercicio1() {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("\nDigite o primeiro número: ");
            String n1 = sc.nextLine();

            System.out.print("Digite o segundo número: ");
            String n2 = sc.nextLine();

            int a = Integer.parseInt(n1);
            int b = Integer.parseInt(n2);

            if (b == 0) {
                System.out.println("Erro: Divisão por zero!");
            } else {
                System.out.println("Resultado: " + (a / b));
            }

        } catch (NumberFormatException e) {
            System.out.println("Erro: Digite apenas números!");
        }
    }

    // Exercício 2
    public static double calcularMedia(int a, int b) {
        if (a < 0 || b < 0) {
            throw new IllegalArgumentException("Números negativos não são permitidos!");
        }
        return (a + b) / 2.0;
    }

    public static void exercicio2() {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("\nDigite o primeiro número: ");
            int a = sc.nextInt();

            System.out.print("Digite o segundo número: ");
            int b = sc.nextInt();

            double media = calcularMedia(a, b);
            System.out.println("Média: " + media);

        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro: Entrada inválida!");
        }
    }

    // Exercício 3
    public static void validarSenha(String senha) throws SenhaFracaException {
        if (senha.length() < 8) {
            throw new SenhaFracaException("Mínimo 8 caracteres!");
        }

        boolean temNumero = false;
        for (int i = 0; i < senha.length(); i++) {
            if (senha.charAt(i) >= '0' && senha.charAt(i) <= '9') {
                temNumero = true;
                break;
            }
        }

        if (!temNumero) {
            throw new SenhaFracaException("Precisa ter pelo menos 1 número!");
        }

        System.out.println("✓ Senha válida!");
    }

    public static void exercicio3() {
        Scanner sc = new Scanner(System.in);

        System.out.print("\nDigite a senha: ");
        String senha = sc.nextLine();

        try {
            validarSenha(senha);
        } catch (SenhaFracaException e) {
            System.out.println("Senha fraca: " + e.getMessage());
        }
    }
}