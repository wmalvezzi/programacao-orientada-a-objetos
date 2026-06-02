package heranca;

//Classe principal para testar Herança, Polimorfismo e Atributos Específicos
public class Jogo {
 public static void main(String[] args) {
     // Criando personagens de diferentes tipos com atributos específicos
     Guerreiro guerreiro = new Guerreiro("Thor", 100, 80);
     Mago mago = new Mago("Merlin", 80, 120);
     Arqueiro arqueiro = new Arqueiro("Legolas", 90, 95);

     // Exibindo informações e ataques (polimorfismo + atributos específicos)
     guerreiro.mostrarInfo();
     guerreiro.atacar(); // Ataque específico do Guerreiro
     guerreiro.levantarEscudo(); // Ação específica do Guerreiro

     mago.mostrarInfo();
     mago.atacar(); // Ataque específico do Mago
     mago.conjurarFeitico(); // Ação específica do Mago

     arqueiro.mostrarInfo();
     arqueiro.atacar(); // Ataque específico do Arqueiro
     arqueiro.dispararFlechaRapida(); // Ação específica do Arqueiro
 }
}