// Caio Augusto Vicente da Cruz
// 1261936785

import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o primeiro número: ");
        double n1 = scanner.nextDouble();
    
        System.out.println("Digite o segundo número: ");
        double n2 = scanner.nextDouble();

        System.out.println("Operações:");
        System.out.println("1- Soma");
        System.out.println("2- Subtração");
        System.out.println("3- Multiplicação");
        System.out.println("4- Divisão");

        System.out.println("Escolha: ");
        int escolha = scanner.nextInt();

         switch (escolha) {
            case 1:
                double r1 = n1 + n2;
                System.out.println("Resultado: " + r1);
                break;

            case 2:
                double r2 = n1 - n2;
                System.out.println("Resultado: " + r2);
                break;

            case 3:
                double r3 = n1 * n2;
                System.out.println("Resultado: " + r3);
                break;

            case 4:
                if (n2 == 0) {
                    System.out.println("Erro: divisão por zero não é permitida.");
                } else {
                    double resultado = n1 / n2;
                    System.out.println("Resultado: " + resultado);
                }
                break;

            default:
                System.out.println("Opção inválida.");
        }

        scanner.close();










        

    
}

}
