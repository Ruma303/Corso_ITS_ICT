package java2.oop.other;

import java.util.Arrays;

public class Ricorsione {
    static void main(String[] args) {
        System.out.println("Fattoriale di 5: " + fattoriale(5));
        System.out.println("Fattoriale di 1: " + fattoriale(1));
        System.out.println("Fattoriale di 0: " + fattoriale(0));

        System.out.println("Fibonacci di 10: " + fibonacci(10));
        System.out.println("Somma di 3,4,5: " + somma(3, 4, 5));

        // ! StackOverflow
        // System.out.println("Risultato test: " + test(5));
    }

    static long fattoriale(int num) {
        if (num <= 0) {
            return 1;
        }
        return num * fattoriale(num - 1);
    }

    static long fibonacci(int num) {
        if (num <= 1) return num;
        return fibonacci(num - 1) + fibonacci(num - 2);
    }

    static long somma(int... nums) {
        if (nums.length == 0) {
            return 0; // caso base: array vuoto → somma 0
        }
        int primo = nums[0];
        int[] resto = Arrays.copyOfRange(nums, 1, nums.length);
        return primo + somma(resto); // chiamata ricorsiva con array più piccolo
    }

    static int test(int n) {
        if (n == 0) return 0;
        return test(n - 2) + 1;
    }
}
