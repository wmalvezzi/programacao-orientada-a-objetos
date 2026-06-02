package metodo_construtor;

public class Main {

	public static void main(String[] args) {
		// Usando o Construtor 1 (sem parâmetros)
        Pessoa pessoa1 = new Pessoa();
        pessoa1.exibirInformacoes();

        System.out.println();

        // Usando o Construtor 2 (com nome e idade)
        Pessoa pessoa2 = new Pessoa("Maria", 25);
        pessoa2.exibirInformacoes();

        System.out.println();

        // Usando o Construtor 3 (com nome, idade e endereço)
        Pessoa pessoa3 = new Pessoa("João", 30, "Rua das Flores, 123");
        pessoa3.exibirInformacoes();

	}
}
