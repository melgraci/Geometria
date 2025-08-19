package Quadrado;

public class Quadrado {

double lado;

public Quadrado(double lado)
{
	 this.lado = lado; 
}



 public double calcularArea()
 {
	return lado * lado; 
 }

 public void desenharQuadrado() 
 {
	 for(int i=0;i<lado;i++) {
		 for(int j=0;j<lado;j++) {
		System.out.print("*"); 
	    
	 }
	 
		 System.out.println(); 
	 }
 }
 

}