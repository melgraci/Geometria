package Quadrado;

public class Retangulo {
int largura;
int altura;


public Retangulo(int base, int altura)
{
	 this.largura = base;
	 this.altura = altura;
	 
	 
}

public double calcularAreaRetangulo()
{
	return largura * altura; 
}
public void desenharRetangulo() 
{
	 for(int i=0;i<altura;i++) {
		 for(int j=0;j<largura;j++) {
		System.out.print("* "); 
	    
	 }
	 
		 System.out.println(); 
	 }
	 
}
}