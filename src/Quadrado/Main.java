package Quadrado;

public class Main {

	public static void main(String[] args) {
		
	
		        
		        Quadrado novoQuadrado = new Quadrado(5);
		        System.out.println("Área do quadrado: " + novoQuadrado.calcularArea());
		        novoQuadrado.desenharQuadrado();

		       
		        Retangulo  novoRetangulo = new Retangulo(5, 3);
		        System.out.println("\nÁrea do retângulo: " + novoRetangulo.calcularAreaRetangulo());
		        novoRetangulo.desenharRetangulo();

		        
		        Triangulo novoTriangulo = new Triangulo(5, 4);
		        System.out.println("\nÁrea do triângulo: " + novoTriangulo.calcularAreaTriangulo());
		        novoTriangulo.desenharTriangulo();

		        Circulo novoCirculo = new Circulo (3);
		        System.out.println("\n Área do círculo: " + novoCirculo.calcularAreaCirculo());
		        novoCirculo.desenharCirculo();
		    }
		

	}


