import java.math.BigDecimal;
import java.util.Scanner;

public class InputReader {
    private final Scanner scanner;

    public InputReader(Scanner scanner) {
        this.scanner = scanner;
    }

    public BigDecimal lerValor(){
        while (true){
            try {
                return new BigDecimal(scanner.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e){
                System.out.println("Valor inválido. Digite um número, por exemplo 10,50.");
            }
        }
    }

    public int lerInteiro(){
        while (true){
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            }catch (NumberFormatException e){
                System.out.println("Número inválido. Digite um número inteiro.");
            }
        }
    }

    public String lerTexto(String message) {
        while (true){
            System.out.println(message);
            String texto = scanner.nextLine().trim();
            if (!texto.isBlank()){
                return texto;
            }
            System.out.println("Digite um texto válido.");
        }
    }
}