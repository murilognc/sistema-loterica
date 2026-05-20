import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class GeradorJogosComErros {

    private static Random random = new Random();

    public static void main(String[] args) {
        String arquivo = "files/jogos_com_erros.csv";
        int quantidade = 200;

        try (FileWriter writer = new FileWriter(arquivo)) {

            writer.write("jogador,n1,n2,n3,n4,n5,n6\n");

            for (int i = 1; i <= quantidade; i++) {

                int tipo = random.nextInt(7);

                switch (tipo) {
                    case 0:
                        writer.write(jogoValido());
                        break;
                    case 1:
                        writer.write(jogoComMenosNumeros());
                        break;
                    case 2:
                        writer.write(jogoComMaisNumeros());
                        break;
                    case 3:
                        writer.write(jogoComNumeroInvalido());
                        break;
                    case 4:
                        writer.write(jogoComRepeticao());
                        break;
                    case 5:
                        writer.write(jogoComTexto());
                        break;
                    case 6:
                        writer.write(linhaCorrompida());
                        break;
                }
            }

            System.out.println("CSV com erros gerado!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static String nome() {
        String[] nomes = {"Joao", "Maria", "Carlos", "Ana", "Lucas"};
        String[] sobrenomes = {"Silva", "Souza", "Oliveira"};
        return nomes[random.nextInt(nomes.length)] + " " +
               sobrenomes[random.nextInt(sobrenomes.length)];
    }

    private static String jogoValido() {
        List<Integer> nums = gerarUnicos(6, 1, 60);
        return formatar(nome(), nums);
    }

    private static String jogoComMenosNumeros() {
        List<Integer> nums = gerarUnicos(4, 1, 60);
        return formatar(nome(), nums);
    }

    private static String jogoComMaisNumeros() {
        List<Integer> nums = gerarUnicos(8, 1, 60);
        return formatar(nome(), nums);
    }

    private static String jogoComNumeroInvalido() {
        List<Integer> nums = gerarUnicos(5, 1, 60);
        nums.add(0); // inválido
        return formatar(nome(), nums);
    }

    private static String jogoComRepeticao() {
        List<Integer> nums = gerarUnicos(5, 1, 60);
        nums.add(nums.get(0));
        return formatar(nome(), nums);
    }

    private static String jogoComTexto() {
        return nome() + ",1,2,abc,4,5,6\n";
    }

    private static String linhaCorrompida() {
        return "LINHA_INVALIDA_SEM_FORMATO\n";
    }

    private static List<Integer> gerarUnicos(int qtd, int min, int max) {
        List<Integer> lista = new ArrayList<>();

        while (lista.size() < qtd) {
            int n = random.nextInt(max) + min;
            if (!lista.contains(n)) {
                lista.add(n);
            }
        }

        return lista;
    }

    private static String formatar(String nome, List<Integer> nums) {
        StringBuilder sb = new StringBuilder();
        sb.append(nome);

        for (Integer n : nums) {
            sb.append(",").append(n);
        }

        sb.append("\n");
        return sb.toString();
    }
}