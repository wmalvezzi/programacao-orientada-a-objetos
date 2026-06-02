package tratamento_excecao_heranca_polimorfismo;

public class Moto extends Veiculo {
    private double combustivelNoTanque;

    public Moto(String marca, String modelo, double consumo, double combustivelNoTanque) {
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
            System.out.println("Moto " + marca + " " + modelo + " percorreu " + distancia + " km.");
        } else {
            throw new CombustivelInsuficienteException("Combustível insuficiente para a moto " + marca + " " + modelo + ".");
        }
    }
}

