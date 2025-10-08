// Contar de 1 até 10 utilizando For

public class Counter {
    public static void main(String[] args) {
        System.out.println("Contar de 1 até com For");

        for(int i = 1; i <= 10; i++) {
            System.out.println(i);
        }

        int i = 1;
        System.out.println("Contar de 1 até com While");

        while(i <= 10) {
            System.out.println(i++);
        }

        int j = 1;
        System.out.println("Contar de 1 até com Do While");

        do {
            System.out.println(j++);
        } while ( j <= 10);
    }
}
