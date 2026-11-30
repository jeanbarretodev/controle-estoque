import java.math.BigDecimal;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final InputReader input = new InputReader(scanner);

     public static void main(String[] args) {
         BigDecimal caixa;
         do {
             System.out.println("Digite o valor inicial do caixa (ex: 1.000,00): ");
             caixa = input.lerValor();
             if (caixa.compareTo(BigDecimal.ZERO) < 0){
                 System.out.println("Digite um valor válido.");
             }
         } while (caixa.compareTo(BigDecimal.ZERO) < 0);


        StockService service = new StockService(caixa, input);

        //produtos de teste
        service.cadastrar("MONITOR", 15, new BigDecimal("750.00"));
        service.cadastrar("SSD", 17, new BigDecimal("500.00"));
        service.cadastrar("MOUSE", 41, new BigDecimal("50.00"));

        int option;
        do {
            System.out.println("========CONTROLE DE ESTOQUE========");
            System.out.printf("Valor de caixa: R$%.2f\n", service.getCaixa());
            System.out.printf("Patrimônio líquido: R$%.2f\n", service.getPatrimonio());
            System.out.println("1. Comprar produto");
            System.out.println("2. Vender produto");
            System.out.println("3. Consultar produto");
            System.out.println("4. Listar todos os produtos");
            System.out.println("5. Remover produto");
            System.out.println("6. Listar produtos com baixa quantidade");
            System.out.println("7. Calcular valor total do estoque");
            System.out.println("0. Sair do programa");

            option = input.lerInteiro();

            switch (option){
                case 1 -> {
                    String name = input.lerTexto("Digite o nome do produto que deseja comprar: ");
                    service.comprar(name);
                }

                case 2 -> {
                    String name = input.lerTexto("Digite o nome do produto que deseja vender: ");
                    service.vender(name);
                }

                case 3 -> {
                    String busca = input.lerTexto("Digite o nome do produto que deseja buscar: ");
                    service.consultar(busca);
                }

                case 4 -> service.listar();

                case 5 -> {
                    String busca = input.lerTexto("Digite o nome do produto que deseja remover: ");
                    service.remover(busca);
                }

                case 6 -> {
                    int quantity;
                    do {
                        System.out.println("Digite a quantidade mínima do produto: ");
                        quantity = input.lerInteiro();
                        if (quantity <= 0){
                            System.out.println("Digite uma quantidade válida.");
                        }
                    } while (quantity <= 0);

                    service.alertaQuantidade(quantity);
                }

                case 7 -> {
                    BigDecimal valor = service.calcularValor();
                    System.out.printf("O valor total do estoque é: R$%.2f \n", valor);
                }

                case 0 -> System.exit(0);
            }
        }while (true);
    }
}