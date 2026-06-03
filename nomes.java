package vetor;

import java.util.Scanner;

public class nomes {

	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);

		String[] nomes = new String[5];

		for (int i = 0; i < 5; i++) {
			System.out.println("Informe um nome: ");
			nomes[i] = ler.next();

		}
		for (int i = 0; i < 5; i++) {
			System.out.println(nomes[i]);
		}
		ler.close();
	}

}
