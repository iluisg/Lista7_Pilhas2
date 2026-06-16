package controller;

import br.edu.fateczl.pilhaint.Pilha;

public class FatController {

	public long fatorial(int valor) {
		// Casos base: fatorial de 0 ou 1 é sempre 1
		if (valor == 0 || valor == 1) {
			return 1;
		}

		Pilha pilha = new Pilha(); // Inicializa a pilha

		// Passo 1: Empilhar os números de 'valor' decrescendo até 1
		while (valor > 1) {
			pilha.push(valor);
			valor--;
		}

		// Passo 2: Desempilhar multiplicando os valores
		long resultado = 1;

		while (!pilha.isEmpty()) { // Uso do isEmpty()
			try {
				int numero = pilha.pop(); // Uso do pop()
				resultado = resultado * numero;
			} catch (Exception e) {
				System.err.println(e.getMessage());
			}
		}

		return resultado;
	}

}
