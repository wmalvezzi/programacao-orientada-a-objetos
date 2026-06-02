package heranca;

//Subclasse: Arqueiro
class Arqueiro extends Personagem {
 private int precisao; // Atributo específico do Arqueiro

 public Arqueiro(String nome, int vida, int precisao) {
     super(nome, vida);
     this.precisao = precisao;
 }

 // Sobrescrita do método atacar
 @Override
 public void atacar() {
     System.out.println(nome + " está disparando uma flecha com precisão de " + precisao + "%!");
 }

 // Método específico do Arqueiro
 public void dispararFlechaRapida() {
     System.out.println(nome + " está disparando várias flechas rapidamente!");
 }
}