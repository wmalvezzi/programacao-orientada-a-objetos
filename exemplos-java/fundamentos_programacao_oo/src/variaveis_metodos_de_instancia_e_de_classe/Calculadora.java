package variaveis_metodos_de_instancia_e_de_classe;

public class Calculadora {

    // Método estático (Método de Classe)
    // Pode ser chamado sem instanciar um objeto da classe
    public static int somar(int a, int b) {
        return a + b;
    }
    // Método de instância
    // Necessita de uma instância da classe para ser chamado
    public int multiplicar(int a, int b) {
        return a * b;
    }

	public static void main(String[] args) {
		 // Chamando o método estático
        System.out.println("Resultado da soma (método estático): " + Calculadora.somar(5, 3));

        // Criando uma instância da classe Calculadora
        Calculadora calc = new Calculadora();

        // Chamando o método de instância
        System.out.println("Resultado da multiplicação (método de instância): " + calc.multiplicar(5, 3));

	}

}
