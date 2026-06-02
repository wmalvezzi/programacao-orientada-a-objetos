package interfaces;

//Classe principal para demonstrar o uso das interfaces
public class Banda {

	public static void main(String[] args) {
		 Violao violao = new Violao();
	        Piano piano = new Piano();
	        Bateria bateria = new Bateria();

	        Instrumento[] instrumentos = {violao, piano, bateria};

	        for (Instrumento instrumento : instrumentos) {
	            instrumento.exibirNome();
	            if (instrumento instanceof Afinavel) {
	                ((Afinavel) instrumento).afinar();
	            }
	            ((InstrumentoMusical) instrumento).tocar();
	            ((InstrumentoMusical) instrumento).parar();
	            System.out.println();
	        }
	    }
	}