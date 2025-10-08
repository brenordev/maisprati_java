import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int intVar = 2147483647;
        long longVar = 9223372036854775807L;
        byte byteVar = 127;
        short shortVar = 32767;

        double doubleVar = 9223372036854775807.0;
        float floatVar = 9223372036854775807.0f;

        char charVar = 'A';

        boolean booleanVar = true;

        System.out.println("intVar = " + intVar);
        System.out.println("longVar = " + longVar);
        System.out.println("byteVar = " + byteVar);
        System.out.println("shortVar = " + shortVar);
        System.out.println("doubleVar = " + doubleVar);
        System.out.println("floatVar = " + floatVar);
        System.out.println("charVar = " + charVar);
        System.out.println("booleanVar = " + booleanVar);

        System.out.printf("%.2f \n", floatVar);
        String name = "Breno Ribeiro";
        System.out.println(name);

        Locale.setDefault(Locale.US);

            int a, b, c;
            double area;

            a = '5';
            b = 7;
            c = 3;

          area = (double)(a + b) / 2 * c;
          System.out.println(area);


        Scanner input = new Scanner(System.in);

        int numero = input.nextInt(); // Captura o próximo número inteiro digitado
        System.out.println("Número: " + numero);
    }
}

