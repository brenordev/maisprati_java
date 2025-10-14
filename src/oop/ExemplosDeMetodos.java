package oop;

public class ExemplosDeMetodos {
    public static void MetodoEstatico(){
        System.out.println("Metodo Estatico");
    }

    public void metodoInstancia() {
        System.out.println("Metodo Abstrato");
    }

    public abstract static class ClasseMetodoAbstrato {
        public abstract void metodoAbstrato();
    }

    public static class SubClasseAbstrata extends ClasseMetodoAbstrato {
        @Override
        public void metodoAbstrato(){
            System.out.println("Metodo Instancia");
        }
    }

    public final void metodoFinal() {
        System.out.println("Metodo Final");
    }

    private void metodoPrivado() {
        System.out.println("Privado");
    }

    public static void main(String[] args) {
        MetodoEstatico();
        ExemplosDeMetodos instancia = new ExemplosDeMetodos();
        instancia.metodoInstancia();

        ExemplosDeMetodos.SubClasseAbstrata teste = new ExemplosDeMetodos.SubClasseAbstrata();
        System.out.println("Metodo Abstrato");
    }

}
