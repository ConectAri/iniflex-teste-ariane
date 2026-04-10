package com.iniflex;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class Principal {

    public static void main(String[] args) {

        DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        NumberFormat formatoNumero = NumberFormat.getInstance(new Locale("pt", "BR"));
        formatoNumero.setMinimumFractionDigits(2);
        formatoNumero.setMaximumFractionDigits(2);


        // -----------------------------------------------
        // 3.1 – INSERIR TODOS OS FUNCIONÁRIOS NA LISTA
        // -----------------------------------------------

        System.out.println("=".repeat(65));
        System.out.println("3.1 – Funcionários inseridos na lista");
        System.out.println("=".repeat(65));

        List<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(new Funcionario("Maria",
                LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João",
                LocalDate.of(1990, 05, 12), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio",
                LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel",
                LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice",
                LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor",
                LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur",
                LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura",
                LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloísa",
                LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena",
                LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));

        System.out.println("Total de funcionários inseridos: " + funcionarios.size());


        // -----------------------------------------------
        // 3.2 – REMOVER O FUNCIONÁRIO "JOÃO"
        // -----------------------------------------------

        System.out.println("\n" + "=".repeat(65));
        System.out.println("3.2 – Removendo o funcionário 'João'");
        System.out.println("=".repeat(65));

        funcionarios.removeIf(f -> f.getNome().equals("João"));

        System.out.println("Funcionário 'João' removido com sucesso!");
        System.out.println("Total após remoção: " + funcionarios.size());


        // -----------------------------------------------
        // 3.3 – IMPRIMIR TODOS OS FUNCIONÁRIOS FORMATADOS
        // -----------------------------------------------

        System.out.println("\n" + "=".repeat(65));
        System.out.println("3.3 – Lista de todos os funcionários");
        System.out.println("=".repeat(65));

        for (Funcionario f : funcionarios) {
            System.out.printf(
                    "Nome: %-10s | Nascimento: %s | Salário: R$ %s | Função: %s%n",
                    f.getNome(),
                    f.getDataNascimento().format(formatoData),
                    formatoNumero.format(f.getSalario()),
                    f.getFuncao()
            );
        }


        // -----------------------------------------------
        // 3.4 – AUMENTO DE 10% NO SALÁRIO DE TODOS
        // -----------------------------------------------

        System.out.println("\n" + "=".repeat(65));
        System.out.println("3.4 – Aumento de 10% no salário");
        System.out.println("=".repeat(65));

        for (Funcionario f : funcionarios) {
            BigDecimal novoSalario = f.getSalario()
                    .multiply(new BigDecimal("1.10"))
                    .setScale(2, RoundingMode.HALF_UP);
            f.setSalario(novoSalario);

            System.out.printf("Nome: %-10s | Novo Salário: R$ %s%n",
                    f.getNome(), formatoNumero.format(f.getSalario()));
        }

        // -----------------------------------------------
        // 3.5 – AGRUPAR FUNCIONÁRIOS POR FUNÇÃO EM UM MAP
        // -----------------------------------------------

        Map<String, List<Funcionario>> porFuncao = funcionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));

        // -----------------------------------------------
        // 3.6 – IMPRIMIR FUNCIONÁRIOS AGRUPADOS POR FUNÇÃO
        // -----------------------------------------------

        System.out.println("\n" + "=".repeat(65));
        System.out.println("3.5 e 3.6 – Funcionários agrupados por função");
        System.out.println("=".repeat(65));

        porFuncao.forEach((funcao, lista) -> {
            System.out.println("\n>>Função: " + funcao);
            lista.forEach(f ->
                    System.out.printf("   %-10s | %s | R$ %s%n",
                            f.getNome(),
                            f.getDataNascimento().format(formatoData),
                            formatoNumero.format(f.getSalario()))
            );
        });

        // -----------------------------------------------
        // 3.7 – ANIVERSARIANTES NOS MESES 10 (OUT) E 12 (DEZ)
        // -----------------------------------------------

        System.out.println("\n" + "=".repeat(65));
        System.out.println("3.7 – Aniversariantes em Outubro (10) e Dezembro (12)");
        System.out.println("=".repeat(65));


        funcionarios.stream()
                .filter(f -> f.getDataNascimento().getMonthValue() == 10
                        || f.getDataNascimento().getMonthValue() == 12)
                .forEach(f -> System.out.printf("Nome: %-10s | Nascimento: %s%n",
                        f.getNome(), f.getDataNascimento().format(formatoData)));


        // -----------------------------------------------
        // 3.8 – FUNCIONÁRIO COM MAIOR IDADE
        // -----------------------------------------------
        System.out.println("\n" + "=".repeat(65));
        System.out.println("3.8 – Funcionário com maior idade");
        System.out.println("=".repeat(65));

        Funcionario maisVelho = funcionarios.stream()
                .min(Comparator.comparing(Funcionario::getDataNascimento))
                .orElseThrow(); // lança exceção se a lista estiver vazia

        // Period.between calcula a diferença entre duas datas
        int idade = Period.between(
                maisVelho.getDataNascimento(), LocalDate.now()).getYears();

        System.out.printf("Nome: %s | Idade: %d anos%n",
                maisVelho.getNome(), idade);


        // -----------------------------------------------
        // 3.9 – LISTA DE FUNCIONÁRIOS EM ORDEM ALFABÉTICA
        // -----------------------------------------------
        System.out.println("\n" + "=".repeat(65));
        System.out.println("3.9 – Funcionários em ordem alfabética");
        System.out.println("=".repeat(65));

        funcionarios.stream()
                .sorted(Comparator.comparing(Funcionario::getNome))
                .forEach(f -> System.out.printf(
                        "Nome: %-10s | Nascimento: %s | Salário: R$ %s | Função: %s%n",
                        f.getNome(),
                        f.getDataNascimento().format(formatoData),
                        formatoNumero.format(f.getSalario()),
                        f.getFuncao()));


        // -----------------------------------------------
        // 3.10 – TOTAL DOS SALÁRIOS
        // -----------------------------------------------
        System.out.println("\n" + "=".repeat(65));
        System.out.println("3.10 – Total dos salários");
        System.out.println("=".repeat(65));

        BigDecimal total = funcionarios.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("Total salários: R$ " + formatoNumero.format(total));

        // -----------------------------------------------
        // 3.11 – QUANTOS SALÁRIOS MÍNIMOS CADA UM GANHA
        // -----------------------------------------------
        System.out.println("\n" + "=".repeat(65));
        System.out.println("3.11 – Quantidade de salários mínimos por funcionário");
        System.out.println("       (Salário mínimo = R$ 1.212,00)");
        System.out.println("=".repeat(65));


        BigDecimal salarioMinimo = new BigDecimal("1212.00");

        funcionarios.forEach(f -> {
            BigDecimal qtd = f.getSalario()
                    .divide(salarioMinimo, 2, RoundingMode.HALF_UP);
            System.out.printf("Nome: %-10s | Salários mínimos: %s%n",
                    f.getNome(), formatoNumero.format(qtd));
        });

        System.out.println("\n" + "=".repeat(65));
        System.out.println("Fim da execução!");
        System.out.println("=".repeat(65));
    }
}

