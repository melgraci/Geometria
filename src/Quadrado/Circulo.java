package Quadrado;

public class Circulo {
double raio;

public Circulo(double raio) {
	this.raio = raio;
		
	
}
public double calcularAreaCirculo()
{
	double pi = 3.14159;
	return pi* raio* raio;
}
public void desenharCirculo() {
	for(int i=0;i<(int)2*raio;i++) {
		 for(int j=0;j<2*raio;j++) {
			 if((i-raio)*(i-raio) + (j-raio)*(j-raio)<=raio*raio) {
				 System.out.print("* ");
			 }
		 }
		 System.out.println(); 
}
}
}