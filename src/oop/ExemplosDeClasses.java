package oop;

public class ExemplosDeClasses {
    public static class ClasseEstatica {
        public static void mostrarMensagem() {
            System.out.println("Mensagem Classe Estáica");
        }
    }

    public class ClasseInterna {
        public void mostrarMensagem(){
                System.out.println("Mensagem Classe Interna");
            }
    }

    public void exemploClasseLocal() {
        class ClasseLocal {
            public void mostrarMensagem( ){
                System.out.println("Mensagem Classe Local");
            }
        }
        ClasseLocal classeLocal = new ClasseLocal();
        classeLocal.mostrarMensagem();
    }

    public abstract static class ClasseAbstrata {
        public abstract void mostrarMensagem();
    }

    public static class SubClasseAbstrata  extends ClasseAbstrata {
        @Override
        public void mostrarMensagem() {
            System.out.println("Mensagem SubClasse Abstrata");
        }
    }

    public sealed class ClasseSelada permits SubClassePermitida {
        public void mostrarMensagem(){
            System.out.println("Mensagem SubClasse Permitida");
        }
    }

    public final class SubClassePermitida extends ClasseSelada {
        @Override
            public void mostrarMensagem() {
            System.out.println("Mensagem Sub Classe Permitida");
        }
    }

    public record ClasseRecord(String nome, int idade) {

    }

    public static void main(String[] args) {
        ClasseEstatica.mostrarMensagem();
        ClasseRecord record = new ClasseRecord("Jaques",20);
        System.out.println(record.nome + record.idade);
    }
}
