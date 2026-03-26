package com.folha;

import com.folha.factory.FolhaPagamentoFactory;
import com.folha.model.Contracheque;
import com.folha.model.Funcionario;
import com.folha.service.ContrachequeImpressaoService;
import com.folha.service.FolhaPagamentoService;

import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final FolhaPagamentoService folhaService = FolhaPagamentoFactory.criar();
    private static final ContrachequeImpressaoService impressao = new ContrachequeImpressaoService();

    public static void main(String[] args) {
        boolean continuar = true;

        while (continuar) {
            exibirMenu();
            int opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {
                case 1 -> calcularFolha();
                case 2 -> exibirAjuda();
                case 0 -> continuar = false;
                default -> System.out.println("\n  Opcao invalida. Tente novamente.\n");
            }
        }

        System.out.println("\nSistema encerrado.");
        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("     SISTEMA DE FOLHA DE PAGAMENTO");
        System.out.println("=".repeat(50));
        System.out.println("  1 - Calcular meu contracheque");
        System.out.println("  2 - Ajuda / Informacoes");
        System.out.println("  0 - Sair");
        System.out.println("=".repeat(50));
    }

    private static void calcularFolha() {
        System.out.println("\n--- DADOS DO FUNCIONARIO ---\n");

        String nome = lerTexto("Seu nome: ");
        String cpf  = lerTexto("Seu CPF: ");

        double salarioBruto = lerDouble("Salario bruto (R$): ");
        while (salarioBruto <= 0) {
            System.out.println("  Salario deve ser maior que zero.");
            salarioBruto = lerDouble("Salario bruto (R$): ");
        }

        int horasExtras = lerInteiro("Horas extras trabalhadas este mes (0 se nenhuma): ");
        while (horasExtras < 0) {
            System.out.println("  Valor nao pode ser negativo.");
            horasExtras = lerInteiro("Horas extras trabalhadas este mes: ");
        }

        boolean temVT = lerSimNao("Voce tem Vale Transporte? (s/n): ");
        double percentualVT = 6.0;
        if (temVT) {
            System.out.println("  (O desconto padrao do VT e 6% do salario bruto)");
            boolean alterarVT = lerSimNao("Deseja usar um percentual diferente? (s/n): ");
            if (alterarVT) {
                percentualVT = lerDouble("Percentual do VT (%): ");
                while (percentualVT <= 0 || percentualVT > 100) {
                    System.out.println("  Percentual invalido (deve ser entre 0 e 100).");
                    percentualVT = lerDouble("Percentual do VT (%): ");
                }
            }
        }

        Funcionario funcionario = new Funcionario(nome, cpf, salarioBruto);
        funcionario.setHorasExtrasTrabalhadas(horasExtras);
        funcionario.setTemValeTransporte(temVT);
        funcionario.setPercentualValeTransporte(percentualVT);

        System.out.println();
        Contracheque contracheque = folhaService.processar(funcionario);
        impressao.imprimir(contracheque);

        System.out.println();
        lerTexto("Pressione ENTER para voltar ao menu...");
    }

    private static void exibirAjuda() {
        String linha = "=".repeat(58);
        String traco = "-".repeat(58);

        System.out.println("\n" + linha);
        System.out.println("              INFORMACOES DO SISTEMA");
        System.out.println(linha);

        // DESCONTOS
        System.out.println("\n  DESCONTOS");
        System.out.println("  " + traco);

        System.out.println("\n  1. INSS - Tabela Progressiva 2024");
        System.out.println("  " + "-".repeat(42));
        System.out.printf("  %-30s %s%n", "Faixa Salarial", "Aliquota");
        System.out.println("  " + "-".repeat(42));
        System.out.printf("  %-30s %s%n", "Ate R$ 1.412,00",           "7,5%");
        System.out.printf("  %-30s %s%n", "R$ 1.412,01 a R$ 2.666,68", "9%");
        System.out.printf("  %-30s %s%n", "R$ 2.666,69 a R$ 4.000,03", "12%");
        System.out.printf("  %-30s %s%n", "R$ 4.000,04 a R$ 7.786,02", "14%");
        System.out.printf("  %-30s %s%n", "Acima de R$ 7.786,02",      "Teto: R$ 908,86");

        System.out.println("\n  2. IRRF - Imposto de Renda Retido na Fonte");
        System.out.println("     Base de calculo = Salario Bruto - INSS");
        System.out.println("  " + "-".repeat(54));
        System.out.printf("  %-32s %-9s %s%n", "Base de Calculo", "Aliquota", "Deducao");
        System.out.println("  " + "-".repeat(54));
        System.out.printf("  %-32s %-9s %s%n", "Ate R$ 2.259,20",            "Isento", "--");
        System.out.printf("  %-32s %-9s %s%n", "R$ 2.259,21 a R$ 2.826,65",  "7,5%",  "R$ 169,44");
        System.out.printf("  %-32s %-9s %s%n", "R$ 2.826,66 a R$ 3.751,05",  "15%",   "R$ 381,44");
        System.out.printf("  %-32s %-9s %s%n", "R$ 3.751,06 a R$ 4.664,68",  "22,5%", "R$ 662,77");
        System.out.printf("  %-32s %-9s %s%n", "Acima de R$ 4.664,68",       "27,5%", "R$ 896,00");

        System.out.println("\n  3. Vale Transporte");
        System.out.println("     Desconto = % do salario bruto (padrao: 6%)");
        System.out.println("     Configuravel individualmente em cada calculo");
        System.out.println("     Aplicado somente se o funcionario tiver o beneficio");

        // ACRESCIMOS
        System.out.println("\n  " + traco);
        System.out.println("\n  ACRESCIMOS");
        System.out.println("  " + traco);

        System.out.println("\n  1. Horas Extras (CLT - adicional de 50%)");
        System.out.println("     Formula  : (Salario Bruto / 220h) x 1,50 x Qtd. horas");
        System.out.println("     Exemplo  : Salario R$ 2.200,00 com 10h extras");
        System.out.printf ("     Resultado: (2200 / 220) x 1,50 x 10 = R$ %.2f%n",
                (2200.0 / 220) * 1.5 * 10);

        System.out.println("\n" + linha);
        lerTexto("\n  Pressione ENTER para voltar ao menu...");
    }

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine().trim();
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                int valor = Integer.parseInt(scanner.nextLine().trim());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("  Digite um numero inteiro valido.");
            }
        }
    }

    private static double lerDouble(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                String entrada = scanner.nextLine().trim().replace(",", ".");
                return Double.parseDouble(entrada);
            } catch (NumberFormatException e) {
                System.out.println("  Digite um valor numerico valido (ex: 3500 ou 3500,00).");
            }
        }
    }

    private static boolean lerSimNao(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim().toLowerCase();
            if (entrada.equals("s") || entrada.equals("sim")) return true;
            if (entrada.equals("n") || entrada.equals("nao") || entrada.equals("nao")) return false;
            System.out.println("  Digite s para sim ou n para nao.");
        }
    }
}