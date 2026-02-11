import java.util.Locale;
import java.util.Scanner;

public class Exemplos {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		double x = 3.3245;
		System.out.printf("%.4f\n", x);

		sc.close();
	}
}
