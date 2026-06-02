package interfaces;

//Classe Bateria que estende Instrumento e implementa InstrumentoMusical
public class Bateria extends Instrumento implements InstrumentoMusical {
 public Bateria() {
     super("Bateria");
 }

 @Override
 public void tocar() {
     System.out.println("Tocando a bateria: batendo nos tambores.");
 }

 @Override
 public void parar() {
     System.out.println("Parando de tocar a bateria.");
 }

 @Override
 public String tipoInstrumento() {
     return "Percussão";
 }
}