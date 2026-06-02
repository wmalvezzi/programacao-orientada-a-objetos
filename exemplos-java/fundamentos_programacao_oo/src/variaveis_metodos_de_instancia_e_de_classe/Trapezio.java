package variaveis_metodos_de_instancia_e_de_classe;

public class Trapezio { // área do trapézio Area = (a+b)h/2 ou h(a+b)/2
	public static float a=10;
	public float b=5;
	public float h=6;

	public static void main(String[] args) {
		Trapezio t1 = new Trapezio(); 
		Trapezio t2 = new Trapezio();
		
		t1.a = 14;
		t2.h = 7;
		float area1 = ((t1.h)*(t1.a + t1.b))/2;
		float area2 = ((t2.h)*(t2.a + t2.b))/2;
		System.out.printf("Area1 = %.2f\n\nArea2 = %.2f", area1, area2);

	}

}
