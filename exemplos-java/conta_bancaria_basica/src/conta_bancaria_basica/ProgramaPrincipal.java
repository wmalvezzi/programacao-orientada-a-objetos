package conta_bancaria_basica;

public class ProgramaPrincipal {

	public static void main(String[] args) {
		// Criando uma pessoa
        Pessoa pessoa1 = new Pessoa("João", 30);

        // Criando uma conta bancária para a pessoa
        ContaBancaria conta1 = new ContaBancaria(pessoa1, 1000.00);

        // Exibindo informações da pessoa
        pessoa1.exibirInformacoes();

        // Exibindo saldo da conta
        conta1.exibirSaldo();

        // Realizando um depósito
        conta1.depositar(200.00);

        // Exibindo saldo após o depósito
        conta1.exibirSaldo();

        // Realizando um saque
        conta1.sacar(150.00);

        // Exibindo saldo após o saque
        conta1.exibirSaldo();

	}

}
