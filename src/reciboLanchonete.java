import java.util.Locale;
import java.util.Scanner;

public class reciboLanchonete {
	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int cod = sc.nextInt();
		int qtd = sc.nextInt();
		double price = 0;
		
		switch (cod) {
		case 1: price = 4.00; break;
		case 2: price = 4.50; break;
		case 3: price = 5.00; break;
		case 4: price = 2.00; break;
		case 5: price = 1.50; break;
		}
		
		double total = price * qtd;
		
		System.out.printf("Total: R$ %.2f\n", total);
		
		sc.close();
	}
}