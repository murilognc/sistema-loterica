import java.util.ArrayList;
import java.util.Random;

public class Concurso {

    private int codigo;
    private ArrayList<Integer> numerosSorteados;

    public Concurso(int codigo) {
        this.codigo = codigo;
        this.numerosSorteados = gerarNumerosSorteados();
    }

    public int getCodigo() {
        return codigo;
    }

    public ArrayList<Integer> getNumerosSorteados() {
        return numerosSorteados;
    }

    private ArrayList<Integer> gerarNumerosSorteados() {
        ArrayList<Integer> numeros = new ArrayList<>();

        Random random = new Random();

        while (numeros.size() < 6) {
            int numero = random.nextInt(60) + 1;
            if (!numeros.contains(numero)) {
                numeros.add(numero);
            }
        }

        return numeros;
    }

    public ArrayList<Integer> getNumerosSorteadosOrdenados() {
        ArrayList<Integer> numerosOrdenados = new ArrayList<>(numerosSorteados);

        Ordenador.bubbleSort(numerosOrdenados);

        return numerosOrdenados;
    }

    @Override
    public String toString() {
        return "Concurso " + codigo + " -> " + getNumerosSorteadosOrdenados();
    }
}