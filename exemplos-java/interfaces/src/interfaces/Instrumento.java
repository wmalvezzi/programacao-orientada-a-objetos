package interfaces;

//Classe Abstrata Instrumento
public abstract class Instrumento {
 protected String nome;

 public Instrumento(String nome) {
     this.nome = nome;
 }

 public void exibirNome() {
     System.out.println("Instrumento: " + nome);
 }
}