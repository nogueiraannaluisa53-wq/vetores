package vetor;

import java.util.Scanner;

public class vetores {

	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);

		int a[] = new int[5];
		int b[] = new int[5];
		int c[] = new int[5];

		for (int i = 0; i < 5; i++) {
			System.out.println("Informe um valor: ");
			a[i] = ler.nextInt();

		}

		for (int i = 0; i < 5; i++) {
			System.out.println("Informe um valor: ");
			b[i] = ler.nextInt();

		}
		for (int i = 0; i < 5; i++) {
			c[i] = a[i] + b[i];

			System.out.println(c[i]);

			ler.close();

		}

	}
}
