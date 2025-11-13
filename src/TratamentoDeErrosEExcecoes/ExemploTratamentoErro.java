package TratamentoDeErrosEExcecoes;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ExemploTratamentoErro {
    static void main(String[] args) {
//        try {
//            int [ ] numeros = {1, 2, 3,};
//            System.out.println(numeros[5]); // Index 5 out of bounds for length 3
//        } catch (ArrayIndexOutOfBoundsException e) {
//            System.out.println("Erro: índice fora dos limites do Array!");
//            e.printStackTrace();
//        } finally {
//            System.out.println("Este bloco é sempre executado, mesmo que ocorra uma exeption");
//        }
//
//        try {
//            FileReader fr = new FileReader("arquivo.txt");
//        } catch (IOException e) {
//            System.out.println("Erro: Erro ao abrir arquivo! " + e.getMessage());
//        }
//
//        try {
//            String texto = null;
//            System.out.println(texto.length());
//        } catch (NullPointerException e) {
//            System.out.println("Erro: Tentativa de acessar um método em um objeto null! " + e.getMessage());
//        }
//
//        abrirArquivo();

        try {
            throw new MyExeption("Erro personalizado");
        } catch (MyExeption e) {
            System.out.println("Erro personalizado! " + e.getMessage());
        }
    }

    public static void abrirArquivo() throws FileNotFoundException {
        FileReader fr = new FileReader("arquivo.txt");
    }

}
