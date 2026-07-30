
package aula1;

import java.util.Random;
import java.util.Arrays;

public class main {

    public static void main(String[] args) {

        int []vetor1 = gerarNumero( 10);
        int []vetor2 = gerarNumero(100);
        int []vetor3 = gerarNumero(10000);
        int []vetor4 = gerarNumero(100000);
        int []vetor5 = gerarNumero(1000000);

        long tempo1 = calcularTempo(vetor1);
        System.out.println("Tempo1: " + (tempo1 / 1000000.0) + " ms");
        long tempo2 = calcularTempo(vetor2);
        System.out.println("Tempo2: " + (tempo2 / 1000000.0) + " ms");
        long tempo3 = calcularTempo(vetor3);
        System.out.println("Tempo3: " + (tempo3 / 1000000.0) + " ms");
        long tempo4 = calcularTempo(vetor4);
        System.out.println("Tempo4: " + (tempo4 / 1000000.0) + " ms");
        long tempo5 = calcularTempo(vetor5);
        System.out.println("Tempo5: " + (tempo5 / 1000000.0) + " ms");

    }

    public static long calcularTempo(int[] vetor) {
        long startTime = System.nanoTime();

        bubblesort(vetor);

        long endTime = System.nanoTime();

        return  (endTime - startTime);
    }

    public static int[] gerarNumero(int tamanho) {

        Random random = new Random();
        int[] vetor = new int[tamanho];

        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = random.nextInt(2000000000);
        }
        return vetor;
    }

    public static void bubblesort(int[] numeros) {
        int n = numeros.length;
        int temporario;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - 1; j++) {
                if (numeros[j] > numeros[j + 1]) {
                    temporario = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temporario;
                }
            }
        }
    }
}
