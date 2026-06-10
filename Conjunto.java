package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class Conjunto {
	public static void main(String[] args) {

		ArrayList<Integer> numeros = new ArrayList<>();
		Scanner ler = new Scanner(System.in);

		System.out.println("Digite 5 números");

		for (int i = 0; i < 5; i++) {
			numeros.add(ler.nextInt());
		}

		int ver = 0;
		for (int numero : numeros) {
			if (numero > 0) {
				ver++;
			}
		}
		if (ver == numeros.size()) {
			System.out.println("Os números são positivos");
		} else {
			System.out.println("Existe números que não são positivos");
		}
		ler.close();
	}
}
