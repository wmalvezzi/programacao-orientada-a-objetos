package tratamento_excecao_heranca_polimorfismo;

import java.util.ArrayList;
import java.util.Scanner;

public class Frota {
    public static void main(String[] args) {
        ArrayList<Veiculo> veiculos = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        // Adicionando veículos à frota
        Carro carro1 = new Carro("Toyota", "Corolla", 22.0, 43.0);
        Moto moto1 = new Moto("Honda", "CB500", 20.0, 15.0);

        veiculos.add(carro1);
        veiculos.add(moto1);

        // Solicitando distância ao usuário
        System.out.print("Digite a distância a ser percorrida (km): ");
        double distancia = scanner.nextDouble();

        // Tentando mover cada veículo
        for (Veiculo veiculo : veiculos) {
            try {
                veiculo.mover(distancia);
            } catch (CombustivelInsuficienteException e) {
                System.out.println(e.getMessage());
            }
        }

        scanner.close();
    }
}

