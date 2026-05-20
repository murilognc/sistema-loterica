import java.util.ArrayList;

public interface IJogo {
    boolean validar() throws JogoInvalidoException;
    ArrayList<Integer> getNumerosOrdenados();
}