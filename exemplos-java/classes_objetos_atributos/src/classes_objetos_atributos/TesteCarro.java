package classes_objetos_atributos;

public class TesteCarro {

	public static void main(String[] args) {

		Carro van = new Carro();
		van.marca = "Toyota";
		van.modelo = "Corolla";
		van.numPassageiros = 5;
		van.capCombustivel = 43;
		van.consumoCombustivel = 0.4;

		System.out.println(van.marca);
		System.out.println(van.modelo);

		Carro fusca = new Carro();
		fusca.marca = "Volkswagen";
		fusca.modelo = "Fusca";
		fusca.numPassageiros = 4;
		fusca.capCombustivel = 30;
		fusca.consumoCombustivel = 0.15;

		System.out.println(fusca.marca);
		System.out.println(fusca.modelo);

	}

}
