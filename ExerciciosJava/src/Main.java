import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    // ==================================================================
    // MÉTODO PRINCIPAL - MENU
    // ==================================================================
    public static void main(String[] args) {
        int opcao;

        do {
            exibirMenu();
            opcao = lerInteiro("Opção: ");
            System.out.println();

            switch (opcao) {
                case 1:
                    exercicio01();
                    break;
                case 2:
                    exercicio02();
                    break;
                case 3:
                    exercicio03();
                    break;
                case 4:
                    exercicio04();
                    break;
                case 5:
                    exercicio05();
                    break;
                case 6:
                    exercicio06();
                    break;
                case 7:
                    exercicio07();
                    break;
                case 8:
                    exercicio08();
                    break;
                case 9:
                    exercicio09();
                    break;
                case 10:
                    exercicio10();
                    break;
                case 11:
                    exercicio11();
                    break;
                case 0:
                    System.out.println("Encerrando o programa. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

            if (opcao != 0) {
                System.out.println("\nPressione ENTER para voltar ao menu...");
                scanner.nextLine();
            }
            System.out.println();

        } while (opcao != 0);

        scanner.close();
    }

    static void exibirMenu() {
        System.out.println("=========================================");
        System.out.println("      LISTA DE EXERCÍCIOS DE PROGRAMAÇÃO");
        System.out.println("=========================================");
        System.out.println(" 1  - Verificador de Número Positivo/Negativo/Zero");
        System.out.println(" 2  - Calculadora de Média com Aprovação");
        System.out.println(" 3  - Tabuada com Laço de Repetição");
        System.out.println(" 4  - Contador de Números Pares e Ímpares");
        System.out.println(" 5  - Calculadora de Fatorial com Validação");
        System.out.println(" 6  - Sequência de Fibonacci");
        System.out.println(" 7  - Sistema de Login com Tentativas");
        System.out.println(" 8  - Calculadora de Potência Sem Operador Nativo");
        System.out.println(" 9  - Validador de Número Primo");
        System.out.println("10  - Menu de Operações com Laço Repetitivo");
        System.out.println("11  - Conversor de Temperatura Completo");
        System.out.println(" 0  - Sair");
        System.out.println("=========================================");
    }

    // ==================================================================
    // MÉTODOS AUXILIARES DE LEITURA
    // ==================================================================
    static int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextInt()) {
            System.out.print("Entrada inválida! Digite um número inteiro: ");
            scanner.next();
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    static double lerDouble(String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextDouble()) {
            System.out.print("Entrada inválida! Digite um número: ");
            scanner.next();
        }
        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor;
    }

    static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }

    // ==================================================================
    // EXERCÍCIO 01 - Verificador de Número Positivo, Negativo ou Zero
    // ==================================================================
    static void exercicio01() {
        System.out.println("--- Exercício 01: Positivo, Negativo ou Zero ---");
        int numero = lerInteiro("Digite um número: ");
        verificarSinal(numero);
    }

    static void verificarSinal(int numero) {
        // Verifica o zero antes para evitar ambiguidades
        if (numero == 0) {
            System.out.println("O número digitado é ZERO");
        } else if (numero > 0) {
            System.out.println("O número " + numero + " é POSITIVO");
        } else {
            System.out.println("O número " + numero + " é NEGATIVO");
        }
    }

    // ==================================================================
    // EXERCÍCIO 02 - Calculadora de Média com Aprovação
    // ==================================================================
    static void exercicio02() {
        System.out.println("--- Exercício 02: Média com Aprovação ---");
        double nota1 = lerNotaValida("Nota 1 (0 a 10): ");
        double nota2 = lerNotaValida("Nota 2 (0 a 10): ");
        double nota3 = lerNotaValida("Nota 3 (0 a 10): ");

        double media = calcularMedia(nota1, nota2, nota3);
        String situacao = obterSituacao(media);

        System.out.printf("Média: %.2f%n", media);
        System.out.println("Situação: " + situacao);
    }

    static double lerNotaValida(String mensagem) {
        double nota;
        do {
            nota = lerDouble(mensagem);
            if (nota < 0 || nota > 10) {
                System.out.println("Nota inválida! Deve estar entre 0 e 10.");
            }
        } while (nota < 0 || nota > 10);
        return nota;
    }

    static double calcularMedia(double n1, double n2, double n3) {
        return (n1 + n2 + n3) / 3.0;
    }

    static String obterSituacao(double media) {
        if (media >= 7.0) {
            return "Aprovado";
        } else if (media >= 5.0) {
            return "Recuperação";
        } else {
            return "Reprovado";
        }
    }

    // ==================================================================
    // EXERCÍCIO 03 - Tabuada com Laço de Repetição
    // ==================================================================
    static void exercicio03() {
        System.out.println("--- Exercício 03: Tabuada ---");
        int numero = lerInteiro("Digite um número: ");
        exibirTabuada(numero);
    }

    static void exibirTabuada(int numero) {
        System.out.println("===== TABUADA DO " + numero + " =====");
        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }
        System.out.println("========================");
    }

    // ==================================================================
    // EXERCÍCIO 04 - Contador de Números Pares e Ímpares
    // ==================================================================
    static void exercicio04() {
        System.out.println("--- Exercício 04: Contador de Pares e Ímpares ---");
        int pares = 0;
        int impares = 0;

        for (int i = 1; i <= 10; i++) {
            int numero = lerInteiro("Digite o " + i + "º número: ");
            if (ehPar(numero)) {
                pares++;
            } else {
                impares++;
            }
        }

        System.out.println("Números pares  : " + pares);
        System.out.println("Números ímpares: " + impares);
    }

    static boolean ehPar(int numero) {
        return numero % 2 == 0;
    }

    // ==================================================================
    // EXERCÍCIO 05 - Calculadora de Fatorial com Validação
    // ==================================================================
    static void exercicio05() {
        System.out.println("--- Exercício 05: Fatorial ---");
        int numero = lerInteiro("Digite um número inteiro não negativo: ");

        if (numero < 0) {
            System.out.println("Erro: fatorial não definido para negativos");
        } else {
            long resultado = calcularFatorial(numero);
            System.out.println(numero + "! = " + resultado);
        }
    }

    static long calcularFatorial(int numero) {
        long resultado = 1; // Inicializa com 1, nunca com 0
        for (int i = 1; i <= numero; i++) {
            resultado *= i;
        }
        return resultado;
    }

    // ==================================================================
    // EXERCÍCIO 06 - Sequência de Fibonacci
    // ==================================================================
    static void exercicio06() {
        System.out.println("--- Exercício 06: Sequência de Fibonacci ---");
        int n = lerInteiro("Digite a quantidade de termos: ");

        if (n <= 0) {
            System.out.println("Erro: n deve ser maior que zero.");
            return;
        }

        exibirFibonacci(n);
    }

    static void exibirFibonacci(int n) {
        System.out.println("Sequência de Fibonacci (" + n + " termos):");

        long anterior = 0;
        long atual = 1;

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            sb.append(anterior).append(" ");
            long proximo = anterior + atual;
            anterior = atual;
            atual = proximo;
        }

        System.out.println(sb.toString().trim());
    }

    // ==================================================================
    // EXERCÍCIO 07 - Sistema de Login com Tentativas
    // ==================================================================
    static final String USUARIO_VALIDO = "admin";
    static final String SENHA_VALIDA = "1234";
    static final int MAX_TENTATIVAS = 3;

    static void exercicio07() {
        System.out.println("--- Exercício 07: Sistema de Login ---");
        System.out.println("(Usuário de teste: admin)");

        String usuario = lerTexto("Usuário: ");
        boolean acessoLiberado = false;

        for (int tentativa = 1; tentativa <= MAX_TENTATIVAS; tentativa++) {
            String senha = lerTexto("Tentativa " + tentativa + " - Senha: ");

            if (validarLogin(usuario, senha)) {
                acessoLiberado = true;
                System.out.println("Acesso liberado! Bem-vindo(a), " + usuario + "!");
                break;
            } else {
                int restantes = MAX_TENTATIVAS - tentativa;
                if (restantes > 0) {
                    System.out.println("Senha incorreta. Tentativas restantes: " + restantes);
                } else {
                    System.out.println("Acesso bloqueado! Entre em contato com o suporte.");
                }
            }
        }
    }

    static boolean validarLogin(String usuario, String senha) {
        return usuario.equals(USUARIO_VALIDO) && senha.equals(SENHA_VALIDA);
    }

    // ==================================================================
    // EXERCÍCIO 08 - Calculadora de Potência Sem Operador Nativo
    // ==================================================================
    static void exercicio08() {
        System.out.println("--- Exercício 08: Potência ---");
        double base = lerDouble("Base: ");
        int expoente = lerInteiro("Expoente (inteiro >= 0): ");

        if (expoente < 0) {
            System.out.println("Erro: expoente deve ser maior ou igual a zero.");
            return;
        }

        double resultado = calcularPotencia(base, expoente);
        System.out.println("Resultado: " + resultado);
    }

    static double calcularPotencia(double base, int expoente) {
        double resultado = 1; // Inicializa com 1, não com a base
        for (int i = 0; i < expoente; i++) {
            resultado *= base;
        }
        return resultado;
    }

    // ==================================================================
    // EXERCÍCIO 09 - Validador de Número Primo
    // ==================================================================
    static void exercicio09() {
        System.out.println("--- Exercício 09: Números Primos em um Intervalo ---");
        int inicio = lerInteiro("Início do intervalo: ");
        int fim = lerInteiro("Fim do intervalo: ");

        if (inicio > fim) {
            System.out.println("Erro: o início deve ser menor ou igual ao fim.");
            return;
        }

        exibirPrimos(inicio, fim);
    }

    static boolean ehPrimo(int numero) {
        if (numero <= 1) {
            return false; // 0 e 1 não são primos
        }
        // Verifica divisores apenas até a raiz quadrada do número
        for (int i = 2; i * i <= numero; i++) {
            if (numero % i == 0) {
                return false;
            }
        }
        return true;
    }

    static void exibirPrimos(int inicio, int fim) {
        System.out.println("Números primos entre " + inicio + " e " + fim + ":");
        StringBuilder sb = new StringBuilder();
        int total = 0;

        for (int numero = inicio; numero <= fim; numero++) {
            if (ehPrimo(numero)) {
                sb.append(numero).append(" ");
                total++;
            }
        }

        System.out.println(sb.toString().trim());
        System.out.println("Total de primos encontrados: " + total);
    }

    // ==================================================================
    // EXERCÍCIO 10 - Menu de Operações com Laço Repetitivo
    // ==================================================================
    static void exercicio10() {
        System.out.println("--- Exercício 10: Menu de Operações Matemáticas ---");
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Soma");
            System.out.println("2 - Subtração");
            System.out.println("3 - Multiplicação");
            System.out.println("4 - Divisão");
            System.out.println("5 - Sair");

            int opcao = lerInteiro("Opção: ");

            if (opcao == 5) {
                continuar = false;
                System.out.println("Retornando ao menu principal...");
                continue;
            }

            if (opcao < 1 || opcao > 5) {
                System.out.println("Opção inválida!");
                continue;
            }

            double op1 = lerDouble("Operando 1: ");
            double op2 = lerDouble("Operando 2: ");

            switch (opcao) {
                case 1:
                    System.out.printf("Resultado: %.2f + %.2f = %.2f%n", op1, op2, somar(op1, op2));
                    break;
                case 2:
                    System.out.printf("Resultado: %.2f - %.2f = %.2f%n", op1, op2, subtrair(op1, op2));
                    break;
                case 3:
                    System.out.printf("Resultado: %.2f x %.2f = %.2f%n", op1, op2, multiplicar(op1, op2));
                    break;
                case 4:
                    if (op2 == 0) {
                        System.out.println("Erro: divisão por zero não permitida!");
                    } else {
                        System.out.printf("Resultado: %.2f / %.2f = %.2f%n", op1, op2, dividir(op1, op2));
                    }
                    break;
            }
        }
    }

    static double somar(double a, double b) {
        return a + b;
    }

    static double subtrair(double a, double b) {
        return a - b;
    }

    static double multiplicar(double a, double b) {
        return a * b;
    }

    static double dividir(double a, double b) {
        return a / b;
    }

    // ==================================================================
    // EXERCÍCIO 11 - Conversor de Temperatura Completo
    // ==================================================================
    static void exercicio11() {
        System.out.println("--- Exercício 11: Conversor de Temperatura ---");
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n=== CONVERSOR DE TEMPERATURA ===");
            System.out.println("1 - Celsius   -> Fahrenheit");
            System.out.println("2 - Celsius   -> Kelvin");
            System.out.println("3 - Fahrenheit -> Celsius");
            System.out.println("4 - Fahrenheit -> Kelvin");
            System.out.println("5 - Kelvin    -> Celsius");
            System.out.println("6 - Kelvin    -> Fahrenheit");
            System.out.println("7 - Sair");

            int opcao = lerInteiro("Opção: ");

            if (opcao == 7) {
                continuar = false;
                System.out.println("Retornando ao menu principal...");
                continue;
            }

            if (opcao < 1 || opcao > 7) {
                System.out.println("Opção inválida!");
                continue;
            }

            double valor = lerDouble("Digite a temperatura: ");
            double resultado;

            switch (opcao) {
                case 1:
                    resultado = celsiusParaFahrenheit(valor);
                    System.out.printf("%.2f°C = %.2f°F%n", valor, resultado);
                    break;
                case 2:
                    resultado = celsiusParaKelvin(valor);
                    System.out.printf("%.2f°C = %.2fK%n", valor, resultado);
                    break;
                case 3:
                    resultado = fahrenheitParaCelsius(valor);
                    System.out.printf("%.2f°F = %.2f°C%n", valor, resultado);
                    break;
                case 4:
                    resultado = fahrenheitParaKelvin(valor);
                    System.out.printf("%.2f°F = %.2fK%n", valor, resultado);
                    break;
                case 5:
                    resultado = kelvinParaCelsius(valor);
                    System.out.printf("%.2fK = %.2f°C%n", valor, resultado);
                    break;
                case 6:
                    resultado = kelvinParaFahrenheit(valor);
                    System.out.printf("%.2fK = %.2f°F%n", valor, resultado);
                    break;
            }
        }
    }

    static double celsiusParaFahrenheit(double celsius) {
        return celsius * 9.0 / 5.0 + 32;
    }

    static double celsiusParaKelvin(double celsius) {
        return celsius + 273.15;
    }

    static double fahrenheitParaCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5.0 / 9.0;
    }

    static double fahrenheitParaKelvin(double fahrenheit) {
        return celsiusParaKelvin(fahrenheitParaCelsius(fahrenheit));
    }

    static double kelvinParaCelsius(double kelvin) {
        return kelvin - 273.15;
    }

    static double kelvinParaFahrenheit(double kelvin) {
        return celsiusParaFahrenheit(kelvinParaCelsius(kelvin));
    }
}