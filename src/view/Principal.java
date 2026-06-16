package view;

import javax.swing.JOptionPane;

import controller.FatController;

public class Principal {

	public static void main(String[] args) {

		FatController fatCtrl = new FatController();

		int n = Integer.MIN_VALUE;

		do {
			n = Integer.parseInt(
					JOptionPane.showInputDialog("Digite um número inteiro de 0 a 10 para calcular o fatorial:"));

			if (n < 0 || n > 10) {
				System.out.println("Valor inválido! O número deve estar entre 0 e 10.");
			}
		} while (n < 0 || n > 10);

		// Chama o método da controller e armazena em um tipo 'long'
		long resultadoFatorial = fatCtrl.fatorial(n);

		// Exibe o resultado final no console
		System.out.println("O fatorial de " + n + "! é igual a: " + resultadoFatorial);

	}

}
