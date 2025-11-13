package ExerciciosGrafos;

public class DependenciaCircularExeption extends Exception{
    public DependenciaCircularExeption (String mensagem) {
        super(mensagem);
    }
}
