package com.tragsa.cursocopilot.calculadora.service;

public class Calculadora {
	public double sumar(double a, double b) {
		return a + b;
	}
	public double restar(double a, double b) {
		return a - b;
	}
	public double multiplicar(double a, double b) {
		return a * b;
	}
	public double dividir(double a, double b) {
		/*if (b == 0) {
			throw new IllegalArgumentException("No se puede dividir por cero");
		}*/
		return a / b;
	}
	public double factorial(int n) {
		if (n < 0) {
			throw new IllegalArgumentException("No se puede calcular el factorial de un número negativo");
		}
		//sustituye el bucle for por programación funcional utilizando IntStream
		return java.util.stream.IntStream.rangeClosed(1, n).reduce(1, (a, b) -> a * b);
	}
	//Crea un método que reciba un número variable de argumentos y devuelva la suma de todos ellos
	//utiliza programación funcional para resolverlo
	public double sumarNumeros(double... numeros) {
		return java.util.Arrays.stream(numeros).sum();
	}
}
