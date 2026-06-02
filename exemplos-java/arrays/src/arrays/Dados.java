package arrays;

public class Dados {

	public static void main(String[] args) {
		/*
		 * double valorDia001 = 25.4; double valorDia002 = 26.8; double valorDia003 = 28.2;
		 * double valorDia004 = 27.5; double valorDia005 = 29.1;
		 */
		double[] valores = new double[365];
		valores[0] = 25.4;
		valores[1] = 26.8;
		valores[2] = 28.2;
		valores[3] = 27.5;
		valores[4] = 29.1;

		System.out.println("O valor do dado no dia 3 é: " + valores[2]);

		System.out.println("O tamanho do array: " + valores.length);

		System.out.println("Valores do array: ");

		for (int i = 0; i < valores.length; i++) {
			System.out.println("O valor do dado no dia " + (i + 1) + " é: " + valores[i]);
		}

		for (double valor : valores) {
			System.out.println(valor);
		}

	}

}