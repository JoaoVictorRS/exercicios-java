
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        Carro carro = new Carro();
        byte stop = 0;

        do {
            if(carro.getEstado().equals("desligado")){
                
            }
        } while (stop != 0);
        
        System.out.println("Programa encerrado.");
        sc.close();
    }

}
