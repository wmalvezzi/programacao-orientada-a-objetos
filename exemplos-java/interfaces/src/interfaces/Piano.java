package interfaces;

//Classe Piano que estende Instrumento e implementa InstrumentoMusical e Afinavel
public class Piano extends Instrumento implements InstrumentoMusical, Afinavel {
 public Piano() {
     super("Piano");
 }

 @Override
 public void tocar() {
     System.out.println("Tocando o piano: pressionando as teclas.");
 }

 @Override
 public void parar() {
     System.out.println("Parando de tocar o piano.");
 }

 @Override
 public String tipoInstrumento() {
     return "Tecla";
 }

 @Override
 public void afinar() {
     System.out.println("Afinando o piano.");
 }
}