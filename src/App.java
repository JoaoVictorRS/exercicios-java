
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        byte option;

        ContaBancaria conta = new ContaBancaria("João", 1000.00);

        do {

            System.out.println("Olá, " + conta.getTitular() + " Escolha uma opção:");
            System.out.println("1 - Ver saldo da conta");
            System.out.println("2 - Ver limite do cheque especial");
            System.out.println("3 - Depositar");
            System.out.println("4 - Sacar");
            System.out.println("5 - Pagar boleto");
            System.out.println("0 - Sair");
            option = sc.nextByte();


            switch (option) {
                case 1:
                    System.out.println("Saldo da conta: R$ " + conta.getSaldo());
                    break;
                case 2:
                    System.out.println("Limite do cheque especial: R$ " + conta.getChequeEspecial());
                    System.out.println("Cheque especial utilizado: R$ " + conta.getChequeEspecialUtilizado());
                    System.out.println("Cheque especial disponível: R$ " + conta.getChequeEspecialDisponivel());
                    break;
                case 3:
                    System.out.println("Digite o valor a ser depositado:");
                    double valorDeposito = sc.nextDouble();
                    conta.depositar(valorDeposito);
                    System.out.println("Depósito realizado com sucesso.");
                    break;
                case 4:
                    System.out.println("Digite o valor a ser sacado:");
                    double valorSaque = sc.nextDouble();
                    if (conta.sacar(valorSaque)) {
                        System.out.println("Saque realizado com sucesso.");
                    } else {
                        System.out.println("Saldo insuficiente.");
                    }
                    break;
                case 5:
                    System.out.println("Digite o valor do boleto:");
                    double valorBoleto = sc.nextDouble();
                    conta.pagarBoleto(valorBoleto);
                    System.out.println("Boleto pago com sucesso.");
                    break;
                default:
                    System.out.println("Opção inválida.");
                    break;
            }

        } while (option != 0);
        
        System.out.println("Programa encerrado.");
        sc.close();
    }

}
