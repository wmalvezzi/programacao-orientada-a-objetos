package tratamento_excecao_heranca_polimorfismo;

public class CombustivelInsuficienteException extends Exception {
 
	private static final long serialVersionUID = 1L;

	public CombustivelInsuficienteException(String mensagem) {
        super(mensagem);
    }
}


