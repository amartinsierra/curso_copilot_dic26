package com.tragsa.cursocopilot.calculos.service;

import java.util.List;

public class CalculosServiceImpl implements CalculosService {

	@Override
	public int totalMayores(int n, List<Integer> lista) {
		int total = 0;
		for (Integer numero : lista) {
			if (numero > n) {
				total++;
			}
		}
		return total;
	}

	@Override
	public List<Integer> menoresQue(int n, List<Integer> lista) {
		// Implementación del método menoresQue con programación funcional
		return lista.stream()
				.filter(numero -> numero < n)
				.toList();
	}

}
