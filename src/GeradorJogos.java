import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class GeradorJogos {

    private static Random random = new Random();

    public static void main(String[] args) {
        String arquivo = "files/jogos.csv";
        int quantidade = 9000000;

        try (FileWriter writer = new FileWriter(arquivo)) {

            writer.write("jogador,n1,n2,n3,n4,n5,n6\n");

            for (int i = 1; i <= quantidade; i++) {
                String nome = gerarNome();

                List<Integer> numeros = gerarJogo();

                writer.write(nome);
                for (Integer n : numeros) {
                    writer.write("," + n);
                }
                writer.write("\n");
            }

            System.out.println("CSV com " + quantidade + " jogos gerado com sucesso!");

        } catch (IOException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static String gerarNome() {

        String[] nomes = {
            "Joao","Maria","Pedro","Ana","Lucas","Mariana","Carlos","Beatriz",
            "Rafael","Camila","Gabriel","Isabela","Bruno","Larissa","Felipe",
            "Juliana","Thiago","Patricia","Gustavo","Fernanda","Leonardo",
            "Aline","Vinicius","Renata","Diego","Tatiane","Matheus","Vanessa",
            "Rodrigo","Carolina","Eduardo","Bianca","Anderson","Priscila",
            "Marcelo","Sabrina","Paulo","Elaine","Alex","Cristiane"
        };

        String[] sobrenomes = {
            "Silva","Souza","Oliveira","Santos","Lima","Pereira","Costa",
            "Rodrigues","Almeida","Nascimento","Araujo","Fernandes","Carvalho",
            "Gomes","Martins","Rocha","Barbosa","Ribeiro","Freitas","Dias",
            "Monteiro","Teixeira","Moreira","Correia","Moura","Batista",
            "Rezende","Nunes","Cardoso","Pinto","Farias","Peixoto","Santana",
            "Cavalcante","Tavares","Coelho","Andrade","Melo","Pacheco","Porto"
        };

        return nomes[random.nextInt(nomes.length)] + " " +
               sobrenomes[random.nextInt(sobrenomes.length)] + " " +
               sobrenomes[random.nextInt(sobrenomes.length)];
    }

    private static List<Integer> gerarJogo() {
        List<Integer> numeros = new ArrayList<>();

        while (numeros.size() < 6) {
            int n = random.nextInt(60) + 1;

            if (!numeros.contains(n)) {
                numeros.add(n);
            }
        }

        return numeros;
    }
}