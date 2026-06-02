package ExemploTratamentoExcecaoSemTratamento;

public class ExemploTratamentoExcecaoSemTratamento {

    public static void main(String[] args) {
        int numerador = 10;
        int denominador = 0;
        int resultado;

        // Tentativa de divisão por zero sem tratamento de exceção
        resultado = numerador / denominador;
        System.out.println("O resultado é: " + resultado);

        System.out.println("Programa continua executando normalmente.");
    }
}
