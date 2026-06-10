package ArrayList;

import java.util.ArrayList;

public class Exemplo3 {
	public static void main(String[] args) {

		ArrayList<Long> numeros = new ArrayList<>();

		numeros.add(10l);
		numeros.add(20l);

		System.out.println(numeros.get(0));
		System.out.println(numeros.get(1));

		numeros.set(1, 25l);
		System.out.println(numeros.get(1));

		numeros.remove(0);
		System.out.println(numeros.get(0));

		System.out.println(numeros.size());

	}
}
