import java.util.Arrays;

/**
 * Implementação de algoritmos clássicos em Java.
 * Compilar: javac Main.java
 * Executar: java Main
 * (Funciona tanto no VS Code quanto no Replit)
 */
public class Main {

    // =====================================================
    // 1) NÚMERO É PRIMO
    // Um número inteiro positivo n é primo se for divisível
    // apenas por 1 e por n.
    // =====================================================
    public static boolean ehPrimo(int n) {
        if (n < 2) return false;              // 0 e 1 não são primos
        if (n == 2) return true;               // 2 é o único primo par
        if (n % 2 == 0) return false;

        // Só precisamos testar divisores até a raiz quadrada de n
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // =====================================================
    // 2) SOMATÓRIO
    // Soma de um conjunto de números.
    // =====================================================
    public static int somatorio(int[] numeros) {
        int soma = 0;
        for (int num : numeros) {
            soma += num;
        }
        return soma;
    }

    // =====================================================
    // 3) FIBONACCI
    // F(0) = 0, F(1) = 1
    // F(n) = F(n-1) + F(n-2), para n > 1
    // =====================================================
    public static long fibonacci(int n) {
        if (n < 0) throw new IllegalArgumentException("n deve ser >= 0");
        if (n == 0) return 0;
        if (n == 1) return 1;

        long anterior = 0;
        long atual = 1;

        for (int i = 2; i <= n; i++) {
            long proximo = anterior + atual;
            anterior = atual;
            atual = proximo;
        }
        return atual;
    }

    // Retorna a sequência de Fibonacci com os primeiros 'quantidade' termos
    public static long[] sequenciaFibonacci(int quantidade) {
        long[] seq = new long[quantidade];
        for (int i = 0; i < quantidade; i++) {
            seq[i] = fibonacci(i);
        }
        return seq;
    }

    // =====================================================
    // 4) MÁXIMO DIVISOR COMUM (MDC)
    // O maior número inteiro que divide 'a' e 'b'.
    // Algoritmo de Euclides.
    // =====================================================
    public static int mdc(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int resto = a % b;
            a = b;
            b = resto;
        }
        return a;
    }

    // =====================================================
    // 5) ORDENAÇÃO - QUICKSORT
    // Ordena um array usando o método Quicksort.
    // =====================================================
    public static int[] quicksort(int[] array) {
        int[] arr = Arrays.copyOf(array, array.length); // não altera o original
        ordenar(arr, 0, arr.length - 1);
        return arr;
    }

    private static void ordenar(int[] arr, int inicio, int fim) {
        if (inicio >= fim) return;

        int indicePivo = particionar(arr, inicio, fim);
        ordenar(arr, inicio, indicePivo - 1);
        ordenar(arr, indicePivo + 1, fim);
    }

    private static int particionar(int[] arr, int inicio, int fim) {
        int pivo = arr[fim];
        int i = inicio - 1;

        for (int j = inicio; j < fim; j++) {
            if (arr[j] <= pivo) {
                i++;
                trocar(arr, i, j);
            }
        }
        trocar(arr, i + 1, fim);
        return i + 1;
    }

    private static void trocar(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // =====================================================
    // 6) CONTAGEM
    // Dado um conjunto de dados com N números de entrada,
    // conta quantos valores inteiros existem entre o primeiro
    // dado (inclusive) e N (inclusive).
    // =====================================================
    public static int contarValores(int[] dados) {
        if (dados.length == 0) return 0;

        int primeiro = dados[0];
        int n = dados.length;

        int contagem = 0;
        for (int valor : dados) {
            if (valor >= primeiro && valor <= n) {
                contagem++;
            }
        }
        return contagem;
    }

    // =====================================================
    // TESTES / DEMONSTRAÇÃO
    // =====================================================
    public static void main(String[] args) {
        System.out.println("===== 1) Número é Primo =====");
        int[] testesPrimo = {2, 7, 10, 17, 1, 0};
        for (int n : testesPrimo) {
            System.out.println(n + " é primo? " + ehPrimo(n));
        }

        System.out.println("\n===== 2) Somatório =====");
        int[] numeros = {1, 2, 3, 4, 5};
        System.out.println("Soma de " + Arrays.toString(numeros) + " = " + somatorio(numeros));

        System.out.println("\n===== 3) Fibonacci =====");
        System.out.println("Termo F(10) = " + fibonacci(10));
        System.out.println("Primeiros 10 termos: " + Arrays.toString(sequenciaFibonacci(10)));

        System.out.println("\n===== 4) Máximo Divisor Comum =====");
        System.out.println("mdc(48, 18) = " + mdc(48, 18));
        System.out.println("mdc(100, 75) = " + mdc(100, 75));

        System.out.println("\n===== 5) Ordenação - Quicksort =====");
        int[] desordenado = {9, 3, 7, 1, 8, 2, 5};
        System.out.println("Antes: " + Arrays.toString(desordenado));
        System.out.println("Depois: " + Arrays.toString(quicksort(desordenado)));

        System.out.println("\n===== 6) Contagem =====");
        int[] dados = {3, 4, 5, 6, 2, 1, 7};
        System.out.println("Dados: " + Arrays.toString(dados) + " | Primeiro=" + dados[0]
                + ", N=" + dados.length + " -> Contagem = " + contarValores(dados));
    }
}