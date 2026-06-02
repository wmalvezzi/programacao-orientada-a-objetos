
import java.util.Scanner;

public class LeituraDadosTeclado {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Digite o seu primeiro nome, idade:");
		String primeiroNome = scan.next();
		int idade = scan.nextInt();
		
		
	
		System.out.println("Você digitou:");
		System.out.println("Primeiro nome: " + primeiroNome);
		System.out.println("Idade: " + idade);
		scan.close();
	}

}