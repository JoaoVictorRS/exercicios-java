
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        Carro carro = new Carro();
        byte stop = 0;
        byte opcao = 0;

        do {
            System.out.println("Escolha uma opção:");
            System.out.println("1 - Ligar o carro");
            System.out.println("2 - Desligar o carro");
            System.out.println("3 - Acelerar");
            System.out.println("4 - Desacelerar");
            System.out.println("5 - Virar à esquerda");
            System.out.println("6 - Virar à direita");
            System.out.println("0 - Sair");

            opcao = sc.nextByte();

            switch (opcao) {
                case 1:
                    System.out.println(carro.ligar());
                    break;
                case 2:
                    System.out.println(carro.desligar());
                    break;
                case 3:
                    carro.acelerar();
                    break;
                case 4:
                    carro.desacelerar();
                    break;
                case 5:
                    carro.virarEsquerda();
                    break;
                case 6:
                    carro.virarDireita();
                    break;
                case 0:
                    stop = 1;
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (stop == 0);
        
        System.out.println("Programa encerrado.");
        sc.close();
    }

}
