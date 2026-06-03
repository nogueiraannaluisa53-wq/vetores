package vetor;

import java.util.Scanner;

public class numeros {

	public static void main(String[] args) {

		int numeros[] = new int[5];
		int soma = 0;

		Scanner ler = new Scanner(System.in);

		for (int i = 0; i < 5; i++) {
			System.out.println("Informe um valor: ");
			numeros[i] = ler.nextInt();

		}
		for (int i = 0; i < 5; i++) {
			System.out.println(numeros[i]);
		}
		ler.close();

		for (int i = 0; i < 5; i++) {
			soma += numeros[i];
		}

		if (soma >= 30) {
			System.out.println("A soma foi de: " + soma);

		}

	}
}
