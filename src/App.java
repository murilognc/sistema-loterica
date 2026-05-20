import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        SistemaMegaSena sistema = new SistemaMegaSena(scanner);
        
        sistema.executar();
        scanner.close();
    }
}
