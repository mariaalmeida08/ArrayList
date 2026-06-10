package ArrayList;

import java.util.ArrayList;
import java.util.Arrays;

public class Exemplo2 {
	public static void main(String[] args) {

		String[] disciplinas = { "Matemática", "Filosofia", "História", "Física" };

		ArrayList<String> novasListas = new ArrayList<String>(Arrays.asList(disciplinas));

		novasListas.add("Geografia");
		novasListas.add("Língua Inglesa");

		for (String i : novasListas) {
			System.out.println("Disciplinas: " + i);
		}
	}
}
