package tratamento_excecao_heranca_polimorfismo;

public class Carro extends Veiculo {
    private double combustivelNoTanque;

    public Carro(String marca, String modelo, double consumo, double combustivelNoTanque) {
        super(marca, modelo, consumo);
        this.combustivelNoTanque = combustivelNoTanque;
    }

    public double getCombustivelNoTanque() { return combustivelNoTanque; }
    public void setCombustivelNoTanque(double combustivelNoTanque) {
        this.combustivelNoTanque = combustivelNoTanque;
    }

    @Override
    public void mover(double distancia) throws CombustivelInsuficienteException {
        double combustivelNecessario = distancia / consumo;
        if (combustivelNoTanque >= combustivelNecessario) {
            combustivelNoTanque -= combustivelNecessario;
            System.out.println("Carro " + marca + " " + modelo + " percorreu " + distancia + " km.");
        } else {
            throw new CombustivelInsuficienteException("Combustível insuficiente para o carro " + marca + " " + modelo + ".");
        }
    }
}

