package heranca;

//Subclasse: Mago
class Mago extends Personagem {
 private int mana; // Atributo específico do Mago

 public Mago(String nome, int vida, int mana) {
     super(nome, vida);
     this.mana = mana;
 }

 // Sobrescrita do método atacar
 @Override
 public void atacar() {
     System.out.println(nome + " está lançando uma bola de fogo com " + mana + " pontos de mana!");
 }

 // Método específico do Mago
 public void conjurarFeitico() {
     System.out.println(nome + " está conjurando um feitiço poderoso!");
 }
}
