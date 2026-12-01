package java1.var_data_1;

public class StringBuilding {
    static void main(String[] args) {
        StringBuilder stringa = new StringBuilder();

        for (int i = 0; i < 1000; i+=30) {
            stringa = stringa.append("i = " + i +"\n");
        }
        System.out.println(stringa);
        System.out.println("Capacità residua: " + stringa.capacity());
        System.out.println("Lunghezza contenuto: " + stringa.length());
    }
}
