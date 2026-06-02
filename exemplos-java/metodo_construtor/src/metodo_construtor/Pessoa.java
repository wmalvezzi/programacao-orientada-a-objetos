package metodo_construtor;

public class Pessoa {
	private String nome;
    private int idade;
    private String endereco;

    // Construtor 1: Sem parâmetros
    public Pessoa() {
        this.nome = "Desconhecido";
        this.idade = 0;
        this.endereco = "Não informado";
    }

    // Construtor 2: Com nome e idade
    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
        this.endereco = "Não informado";
    }

    // Construtor 3: Com nome, idade e endereço
    public Pessoa(String nome, int idade, String endereco) {
        this.nome = nome;
        this.idade = idade;
        this.endereco = endereco;
    }

    public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Endereço: " + endereco);
    }

}
