package tratamento_de_excecao;

public class ExemploTratamentoExcecao {

	public static void main(String[] args) {
		int numerador = 10;
        int denominador = 0;
        int resultado;

        try {
            // Tentativa de divisão por zero
            resultado = numerador / denominador;
            System.out.println("O resultado é: " + resultado);
        } catch (ArithmeticException e) {
            // Captura da exceção e tratamento
            System.out.println("Erro: Não é possível dividir por zero.");
        }

        System.out.println("Programa continua executando normalmente.");
    }

	}
		


