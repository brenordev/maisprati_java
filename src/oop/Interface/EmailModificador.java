package oop.Interface;

public class EmailModificador implements EnviadorNotificacao{
    @Override
    public void enviar(String destino, String mensagem) {
        System.out.println("E-mail para: " + destino + ":" + mensagem);
    }

    public static interface EnviadorNotificacao {
        void enviar(String destino, String mensagem);
    }
}

