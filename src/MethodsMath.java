public class MethodsMath {
    public static void main(String[] args) {
        System.out.println("Arredondar número");
        double num = 50.30;
        double arredondado = Math.round(num);
        System.out.println(arredondado +"\n"); // 50.0

        System.out.println("Arredondar para baixo");
        System.out.println(arredondado +"\n"); // 50.0

        System.out.println("Arredondar número para cima");
        System.out.println(Math.ceil(num) + "\n"); // 51.00

        System.out.println("Raíz quadrada de um número");
        System.out.println(Math.sqrt(num) + "\n"); // 7.092249290598858

        System.out.println("Valor absoluto");
        System.out.println(Math.abs(num) + "\n"); // 50.3

        System.out.println("Valor aleatório");
        System.out.println(Math.random() + "\n"); // 0.46801663582637254
    }
}
