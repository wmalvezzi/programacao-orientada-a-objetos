package lista_1;

import java.util.Scanner;

public class MediaPonderada {

	public static void main(String[] args) {
		// Cria um objeto Scanner para receber a entrada do usuário
		Scanner scan = new Scanner(System.in);

		// Declaração das variáveis para armazenar as notas e os pesos
		double nota1, nota2, nota3;
		double peso1, peso2, peso3;

		// Solicita ao usuário que insira as três notas
		System.out.print("Digite a primeira nota: ");
		nota1 = scan.nextDouble();

		System.out.print("Digite o peso da primeira nota: ");
		peso1 = scan.nextDouble();

		System.out.print("Digite a segunda nota: ");
		nota2 = scan.nextDouble();

		System.out.print("Digite o peso da segunda nota: ");
		peso2 = scan.nextDouble();

		System.out.print("Digite a terceira nota: ");
		nota3 = scan.nextDouble();

		System.out.print("Digite o peso da terceira nota: ");
		peso3 = scan.nextDouble();

		// Calcula a média ponderada
		double somaPesos = peso1 + peso2 + peso3;
		double mediaPonderada = (nota1 * peso1 + nota2 * peso2 + nota3 * peso3) / somaPesos;

		// Exibe o resultado da média ponderada
		System.out.println("A média ponderada das notas é: " + mediaPonderada);

		// Fecha o objeto Scanner
		scan.close();

	}

}
