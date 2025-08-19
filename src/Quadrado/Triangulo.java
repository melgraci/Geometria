package Quadrado;

public class Triangulo {
int base;
int altura;
 
public Triangulo(int base, int altura) {
	this.base = base;
	this.altura = altura;
}
public double calcularAreaTriangulo() {
	return base * altura/2.0;
}
public void desenharTriangulo() {

	for(int i=1;i<=altura;i++) {
		for(int j=1;j<=i;j++) {
			System.out.print("* ");
		}
		System.out.println();
	}
	
	
}
}

