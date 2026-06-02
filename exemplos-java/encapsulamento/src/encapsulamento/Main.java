package encapsulamento;

public class Main {

	public static void main(String[] args) {
        // Testando o encapsulamento
        Pessoa pessoa = new Pessoa("Pedro", 25, "Rua A, 123");
        pessoa.exibirInformacoes();
        
        System.out.println("\nConstrutor sem Parâmetros:");
        
        Pessoa pessoa_1 = new Pessoa();
        pessoa_1.exibirInformacoes();

        // Modificando os atributos usando os métodos setters
        pessoa.setNome("Pablo");
        pessoa.setIdade(30);
        pessoa.setEndereco("Rua B, 456");

        System.out.println("\nInformações atualizadas:");
        pessoa.exibirInformacoes();
        
        System.out.println();

        // Exibindo informações utilizando apenas os getters
        System.out.println("\nUsando getters diretamente:");
        System.out.println("Nome: " + pessoa.getNome());
        System.out.println("Idade: " + pessoa.getIdade());
        System.out.println("Endereço: " + pessoa.getEndereco());
    }
}