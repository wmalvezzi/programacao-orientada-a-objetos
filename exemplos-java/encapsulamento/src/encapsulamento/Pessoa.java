package encapsulamento;

public class Pessoa {
    private String nome;
    private int idade;
    private String endereco;

    // Construtor 1: Sem parâmetros
    public Pessoa() {
        this.setNome("Desconhecido");
        this.setIdade(0);
        this.setEndereco("Não informado");
    }

    // Construtor 2: Com nome e idade
    public Pessoa(String nome, int idade) {
        this.setNome(nome);
        this.setIdade(idade);
        this.setEndereco("Não informado");
    }

    // Construtor 3: Com nome, idade e endereço
    public Pessoa(String nome, int idade, String endereco) {
        this.setNome(nome);
        this.setIdade(idade);
        this.setEndereco(endereco);
    }

    // Métodos Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        if (idade >= 0) {
            this.idade = idade;
        } else {
            System.out.println("Idade inválida.");
        }
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    // Método para exibir as informações
    public void exibirInformacoes() {
        System.out.println("Nome: " + getNome());
        System.out.println("Idade: " + getIdade());
        System.out.println("Endereço: " + getEndereco());
    }
}