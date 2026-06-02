package heranca;

//Subclasse: Guerreiro
class Guerreiro extends Personagem {
 private int forca; // Atributo específico do Guerreiro

 public Guerreiro(String nome, int vida, int forca) {
     super(nome, vida); // Chama o construtor da classe base
     this.forca = forca;
 }

 // Sobrescrita do método atacar
 @Override
 public void atacar() {
     System.out.println(nome + " está atacando com uma espada com força " + forca + "!");
 }

 // Método específico do Guerreiro
 public void levantarEscudo() {
     System.out.println(nome + " está levantando o escudo para se defender!");
 }
}

