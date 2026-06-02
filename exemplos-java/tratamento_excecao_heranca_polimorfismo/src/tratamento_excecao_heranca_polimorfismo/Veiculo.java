package tratamento_excecao_heranca_polimorfismo;

public abstract class Veiculo {
    protected String marca;
    protected String modelo;
    protected double consumo; // km/l

    public Veiculo(String marca, String modelo, double consumo) {
        this.marca = marca;
        this.modelo = modelo;
        this.consumo = consumo;
    }

    // Getters e Setters
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public double getConsumo() { return consumo; }
    public void setConsumo(double consumo) { this.consumo = consumo; }

    public abstract void mover(double distancia) throws CombustivelInsuficienteException;
}

