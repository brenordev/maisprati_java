public class StringMethods {
    public static void main(String[] args) {

        System.out.println("Comprimento da String");
        String texto = "Grêmio é maior que aquele time";
        int comprimento = texto.length();
        System.out.println(comprimento  + "\n"); // 30

        System.out.println("Converter texto em maiúsculo");
        String maiusculo = texto.toUpperCase();
        System.out.println(maiusculo + "\n"); // GRÊMIO É MAIOR QUE AQUELE TIME

        System.out.println("Converter texto em minúsculo" );
        String minusculo = texto.toLowerCase();
        System.out.println(minusculo + "\n"); // grêmio é maior que aquele time

        System.out.println("Se contem ou não" );
        boolean contem = texto.contains("Grêmio");
        System.out.println(contem + "\n"); // true

        System.out.println("Substituir string" );
        String substituto = texto.replace("time", "Grupo");
        System.out.println(substituto + "\n"); // Grêmio é maior que aquele Grupo

        System.out.println("Retornar uma parte da String" );
        String substring = texto.substring(0, 6); // beginIndex = 0 | endIndex = 6
        System.out.println(substring); // Grêmio
    }
}
