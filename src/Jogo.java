import java.util.ArrayList;

public class Jogo implements IJogo {

    private String jogador;
    private ArrayList<Integer> numeros;

    public Jogo(String jogador, ArrayList<Integer> numeros) throws JogoInvalidoException {
        this.jogador = jogador;
        this.numeros = numeros;

        validar();
    }

    public String getJogador() {
        return jogador;
    }

    public ArrayList<Integer> getNumeros() {
        return numeros;
    }

    @Override
    public boolean validar() throws JogoInvalidoException {
        if (numeros.size() != 6) {
            throw new JogoInvalidoException("O jogo deve possuir exatamente 6 números.");
        }

        for (Integer numero : numeros) {
            if (numero < 1 || numero > 60) {
                throw new JogoInvalidoException("Os números devem estar entre 1 e 60.");
            }
        }

        for (int i = 0; i < numeros.size(); i++) {
            for (int j = i + 1; j < numeros.size(); j++) {
                if (numeros.get(i).equals(numeros.get(j))) {
                    throw new JogoInvalidoException("O jogo não pode possuir números repetidos.");
                }
            }
        }
        return true;
    }

    @Override
    public ArrayList<Integer> getNumerosOrdenados() {
        ArrayList<Integer> numerosOrdenados = new ArrayList<>(numeros);
        Ordenador.bubbleSort(numerosOrdenados);

        return numerosOrdenados;
    }

    @Override
    public String toString() {
        return "Jogador: " + jogador + " | Números: " + getNumerosOrdenados();
    }
}