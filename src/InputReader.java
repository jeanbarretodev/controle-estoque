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
                String texto = scanner.nextLine().trim();
                if (texto.contains(",")){
                    texto = texto.replace(".", "").replace(",", ".");
                } else if (texto.matches("[1-9]\\d{0,2}(\\.\\d{3})+")){
                    texto = texto.replace(".", "");
                }
                return new BigDecimal(texto);
            } catch (NumberFormatException e){
                System.out.println("Valor inválido. Digite um número, por exemplo 1.000,00.");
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