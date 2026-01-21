import java.util.Scanner;

public class CalculadoraBasica {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        String escolha = "a";

        System.out.println("Escolha a operação que deseja realizar:");
        System.out.println("1 - Soma");
        System.out.println("2 - subtração");
        System.out.println("3 - multiplicação");
        System.out.println("4 - divisão");
        System.out.print("Escolha: ");
        int operacao = leitor.nextInt();

        switch (operacao) {
            case 1:
                System.out.println("Operação escolhida foi soma");
                escolha = "somar";
                break;

            case 2:
                System.out.println("Operação escolhida foi subtração");
                escolha = "subtrair";
                break;

            case 3:
                System.out.println("Operação escolhida foi multiplicação");
                escolha = "multiplicação";
                break;

            case 4:
                System.out.println("Operação escolhida foi divisão");
                escolha = "divisão";
                break;

            default:
                System.out.println("Operação não existe");
                System.out.println("Encerrando o programa...");
                System.exit(0);
                break;
        }
        
        double resultado = 0;

        System.out.print("Escolha o primeiro numero: ");
        double n1 = leitor.nextDouble();
        leitor.nextLine();

        System.out.print("Escolha o segundo numero: ");
        double n2 = leitor.nextDouble();
        leitor.nextLine();
        
        switch (escolha) {
            case "somar":
                resultado = somar(n1, n2);
                break;

            case "subtrair":
                resultado = subtrair(n1, n2);
                break;

            case "multiplicação":
                resultado = multiplicacao(n1, n2);
                break;

            case "divisão":
                resultado = divisao(n1, n2);
                break;

            default:
                System.out.println("Equação inexistente...");
                System.exit(0);
                break;
        }

        switch (escolha) {
            case "somar":
                System.out.print("O resultado da soma foi: " + resultado);
                break;

            case "subtrair":
                System.out.print("O resultado da subtração foi: " + resultado);
                break;

            case "multiplicação":
                System.out.print("O resultado da multiplicação foi: " + resultado);
                break;

            case "divisão":
                System.out.print("O resultado da divisão foi: " + resultado);
                break;
        }

        leitor.close();

    }

    public static double somar(double a, double b){
        return a+b;
    }

    public static double subtrair(double a, double b){
        return a-b;
    }

    public static double multiplicacao(double a, double b){
        return a*b;
    }

    public static double divisao(double a, double b){
        return a/b;
    }

}