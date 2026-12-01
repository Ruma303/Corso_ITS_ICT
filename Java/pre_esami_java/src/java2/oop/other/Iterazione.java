package java2.oop.other;

public class Iterazione {
    static void main(String[] args) {
        System.out.println("Fattoriale iterativo di 5: " + fattorialeIterativo(5));
    }

    static long fattorialeIterativo(int num) {
        if (num <= 0) return 1;
        long result = 1;
        for (int i = 1; i <= num; i++) {
            result *= i;
        }
        return result;
    }
}
