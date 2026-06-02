package lista_1;
import java.util.Scanner;

public class Calculo_Soma {
	public static void main(String[] args) {
        // Cria um objeto Scanner para receber a entrada do usuário
        Scanner scan = new Scanner(System.in);

        // Declaração das variáveis para armazenar os quatro números
        int num1, num2, num3, num4;

        // Solicita ao usuário que insira os quatro números inteiros
        System.out.print("Digite o primeiro número: ");
        num1 = scan.nextInt();

        System.out.print("Digite o segundo número: ");
        num2 = scan.nextInt();

        System.out.print("Digite o terceiro número: ");
        num3 = scan.nextInt();

        System.out.print("Digite o quarto número: ");
        num4 = scan.nextInt();

        // Calcula a soma dos quatro números
        int soma = num1 + num2 + num3 + num4;

        // Exibe o resultado da soma
        System.out.println("A soma dos quatro números é: " + soma);

        // Fecha o objeto Scanner
        scan.close();
	}
}
