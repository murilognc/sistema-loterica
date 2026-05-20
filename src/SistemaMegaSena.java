import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class SistemaMegaSena {

    private Scanner scanner;
    private ArrayList<Jogo> jogos = new ArrayList<>();
    private ArrayList<Concurso> concursos = new ArrayList<>();

    SistemaMegaSena(Scanner scanner) {
        this.scanner = scanner;
    }

    public void executar() {
        int opcao;
        do {
            exibirMenu();
            opcao = lerOpcao();
            switch (opcao) {
                case 1:
                    cadastrarJogoManual();
                    break;
                case 2:
                    listarJogos();
                    break;
                case 3:
                    cadastrarJogosCSV();
                    break;
                case 4:
                    gerarSorteioConcurso();
                    break;
                case 5:
                    conferirAcertosJogos();
                    break;
                case 6:
                    exportarJogosPremiadosCSV();
                    break;
                case 7:
                    System.out.println("Sistema encerrado.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 7);
    }

    private void exibirMenu() {
        System.out.println("\n=========== MEGA-SENA ===========");
        System.out.println("1. Cadastrar novo jogo manualmente");
        System.out.println("2. Listar todos os jogos cadastrados");
        System.out.println("3. Carregar jogos a partir de um arquivo CSV");
        System.out.println("4. Gerar novo sorteio (concurso)");
        System.out.println("5. Conferir jogo e verificar acertos");
        System.out.println("6. Gerar novo arquivo CSV com jogos premiados");
        System.out.println("7. Sair do sistema");
        System.out.print("Escolha uma opção: ");
    }

    private int lerOpcao() {
        try {
            int opcao = scanner.nextInt();
            scanner.nextLine();
            return opcao;
        } catch (Exception e) {
            scanner.nextLine();
            return -1;
        }
    }

    public void cadastrarJogoManual() {
        try {
            System.out.print("Digite o nome do jogador: ");
            String jogador = scanner.nextLine();

            ArrayList<Integer> numeros = new ArrayList<>();

            System.out.println("Digite os 6 números do jogo:");

            for (int i = 0; i < 6; i++) {
                System.out.print("Número " + (i + 1) + ": ");
                int numero = scanner.nextInt();
                numeros.add(numero);
            }
            scanner.nextLine();

            Jogo jogo = new Jogo(jogador, numeros);
            jogos.add(jogo);

            System.out.println("Jogo cadastrado com sucesso!");
        } catch (JogoInvalidoException e) {
            System.out.println("Erro ao cadastrar jogo: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Entrada inválida.");
            scanner.nextLine();
        }
    }

    public void listarJogos() {
        if (jogos.isEmpty()) {
            System.out.println("Nenhum jogo cadastrado.");
            return;
        }
        System.out.println("\n===== LISTA DE JOGOS =====");
        for (Jogo jogo : jogos) {
            System.out.println(jogo);
        }
    }

    public void cadastrarJogosCSV() {
        try {
            System.out.print("Digite o nome do arquivo CSV: ");
            String nomeArquivo = scanner.nextLine();

            String pathString = "files";

            File arquivo = new File(pathString + "/" + nomeArquivo);

            Scanner leitor = new Scanner(arquivo);

            if (leitor.hasNextLine()) {
                leitor.nextLine();
            }

            int linha = 1;
            int adicionados = 0;

            while (leitor.hasNextLine()) {
                linha++;
                try {
                    String linhaArquivo = leitor.nextLine();
                    String[] dados = linhaArquivo.split(",");
                    String jogador = dados[0];
                    ArrayList<Integer> numeros = new ArrayList<>();

                    for (int i = 1; i <= 6; i++) {
                        numeros.add(Integer.parseInt(dados[i]));
                    }

                    Jogo jogo = new Jogo(jogador, numeros);
                    jogos.add(jogo);
                    adicionados++;
                } catch (JogoInvalidoException e) {
                    System.out.println("Linha " + linha + " inválida: " + e.getMessage());
                } catch (NumberFormatException e) {
                    System.out.println("Linha " + linha + " possui valores não numéricos.");
                } catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println("Linha " + linha + " possui quantidade inválida de colunas.");
                }
            }
            leitor.close();
            System.out.println(adicionados + " jogos adicionados com sucesso.");
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo não encontrado.");
        }
    }

    public void gerarSorteioConcurso() {
        int codigo = concursos.size() + 1;

        Concurso concurso = new Concurso(codigo);

        concursos.add(concurso);

        System.out.println("\n===== NOVO CONCURSO =====");
        System.out.println(concurso);
    }

    public void conferirAcertosJogos() {
        if (concursos.isEmpty()) {
            System.out.println("Nenhum concurso foi gerado.");
            return;
        }

        if (jogos.isEmpty()) {
            System.out.println("Nenhum jogo cadastrado.");
            return;
        }

        Concurso concurso = solicitarConcursoByScanner();

        System.out.println("\n===== RESULTADO DO CONCURSO =====");
        System.out.println(concurso.getNumerosSorteadosOrdenados());

        boolean possuiPremiados = false;

        Map<String, Integer> resultadoQuantidade = new HashMap<>();

        resultadoQuantidade.put("quadra", 0);
        resultadoQuantidade.put("quina", 0);
        resultadoQuantidade.put("sena", 0);

        for (Jogo jogo : jogos) {
            int acertos = contarAcertos(jogo, concurso);

            if (acertos >= 4) {
                possuiPremiados = true;
                String resultado = obterResultado(acertos);

                resultadoQuantidade.put(
                    resultado,
                    resultadoQuantidade.get(resultado) + 1
                );
                System.out.println(
                    jogo.getJogador() +
                    " acertou " +
                    acertos +
                    " números -> " +
                    resultado.toUpperCase()
                );
            }
        }

        if (!possuiPremiados) {
            System.out.println("Nenhum jogo premiado.");
        } else {
            System.out.println("\n===== RESUMO DE PREMIADOS =====");
            resultadoQuantidade.forEach((resultado, quantidade) -> {
                System.out.println(
                    resultado.toUpperCase() + ": " + quantidade
                );
            });
        }
    }

    public void exportarJogosPremiadosCSV() {
        if (concursos.isEmpty()) {
            System.out.println("Nenhum concurso foi gerado.");
            return;
        }

        Concurso concurso = solicitarConcursoByScanner();

        try {
            FileWriter writer = new FileWriter("files/jogos_premiados_concurso_" + concurso.getCodigo() + ".csv");

            writer.write("jogador,n1,n2,n3,n4,n5,n6,resultado\n");

            int quantidadePremiados = 0;

            for (Jogo jogo : jogos) {
                int acertos = contarAcertos(jogo, concurso);
                if (acertos >= 4) {
                    quantidadePremiados++;
                    writer.write(jogo.getJogador());
                    for (Integer numero : jogo.getNumerosOrdenados()) {
                        writer.write("," + numero);
                    }
                    writer.write("," + obterResultado(acertos));
                    writer.write("\n");
                }
            }
            writer.close();
            System.out.println("Arquivo jogos_premiados_concurso_" + concurso.getCodigo() + ".csv gerado com sucesso!");
            System.out.println("Quantidade de jogos premiados: " + quantidadePremiados);
        } catch (IOException e) {
            System.out.println("Erro ao gerar arquivo CSV.");
        }
    }

    private int contarAcertos(Jogo jogo, Concurso concurso) {
        int acertos = 0;
        for (Integer numero : jogo.getNumeros()) {
            if (concurso.getNumerosSorteados().contains(numero)) {
                acertos++;
            }
        }
        return acertos;
    }

    private String obterResultado(int acertos) {
        if (acertos == 6) {
            return "sena";
        }
        if (acertos == 5) {
            return "quina";
        }
        return "quadra";
    }

    private Concurso getConcursoPorCodigo(int codigo) {
        for (Concurso concurso : concursos) {
            if (concurso.getCodigo() == codigo) {
                return concurso;
            }
        }
        return null;
    }

   private Concurso solicitarConcursoByScanner() {
        while (true) {
            try {
                System.out.print("Digite o número do concurso: ");

                int numeroConcurso = scanner.nextInt();
                scanner.nextLine();

                Concurso concurso = getConcursoPorCodigo(numeroConcurso);

                if (concurso != null) {
                    return concurso;
                }

                System.out.println("Concurso não encontrado.");
            } catch (java.util.InputMismatchException e) {
                System.out.println("Digite apenas números inteiros.");
                scanner.nextLine();
            }
        }
    }
}