package interfaces;

// Classe Violao que estende Instrumento e implementa InstrumentoMusical e Afinavel
public class Violao extends Instrumento implements InstrumentoMusical, Afinavel {
    public Violao() {
        super("Violão");
    }

    @Override
    public void tocar() {
        System.out.println("Tocando o violão: dedilhando as cordas.");
    }

    @Override
    public void parar() {
        System.out.println("Parando de tocar o violão.");
    }

    @Override
    public String tipoInstrumento() {
        return "Corda";
    }

    @Override
    public void afinar() {
        System.out.println("Afinando o violão.");
    }
}
