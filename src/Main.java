import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String nomeCliente = "John Snow";
        String tipoConta = "Corrente";
        double saldoInicial = 1000;
        int opcao = 0;


        System.out.println("**************************************************************\n");
        System.out.println("Nome: " + nomeCliente + "\nConta: " + tipoConta + "\nSaldo: " + saldoInicial);
        System.out.println("\n**************************************************************");


        String menu = """
                \n******** MENU ********
                
                1.Consultar saldo
                2.Receber valor
                3.Transferir valor
                4.Sair
                
                """;

        Scanner leitura = new Scanner(System.in);

        while (opcao != 4) {
            System.out.println(menu);
        System.out.println("Digite uma opção: ");
        opcao = leitura.nextInt();


        switch (opcao) {
            case 1:
                System.out.println("Seu saldo disponível é: " + saldoInicial);
                break;

            case 2:
                Scanner valorRecebe = new Scanner(System.in);
                System.out.println("Digite o valor que você deseja receber: ");
                double ganho = valorRecebe.nextDouble();
                saldoInicial += ganho;
                System.out.println("Seu saldo atual é de: " + saldoInicial);
                break;

            case 3:
                Scanner valorPago = new Scanner(System.in);
                System.out.println("Digite o valor que você deseja transferir: ");
                double gasto = valorPago.nextDouble();

                if (saldoInicial < gasto) {
                    System.out.println("Você não tem saldo suficiente para realizar esta transferência.");
                } else {
                    saldoInicial -= gasto;
                    System.out.println("Seu saldo atual é de: " + saldoInicial);
                }
                break;

            case 4:
                System.out.println("ENCERRANDO");
                break;

            default:
                System.out.println("Opção inválida");


            }


        }
    }
}
