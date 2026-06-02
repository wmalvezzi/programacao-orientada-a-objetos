package heranca;

//Classe base: Personagem
class Personagem {
 protected String nome;
 protected int vida;

 public Personagem(String nome, int vida) {
     this.nome = nome;
     this.vida = vida;
 }

 // Método que pode ser sobrescrito pelas subclasses (polimorfismo)
 public void atacar() {
     System.out.println(nome + " está atacando com soco básico!");
 }

 public void mostrarInfo() {
     System.out.println("Nome: " + nome + ", Vida: " + vida);
 }
}
