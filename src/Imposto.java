import java.util.Locale;
import java.util.Scanner;

public class Imposto {
	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		double salary = sc.nextDouble();
		double tax = 0;
		double firstRange = 1000 * 0.08;
		double secondRange = 1500 * 0.18;

		if (salary <= 2000.0) {
			tax = 0.0;
		} else if (salary <= 3000.0) {
			tax = (salary - 2000.0) * 0.08;
		} else if (salary <= 4500.0) {
			tax = (salary - 3000.0) * 0.18 + firstRange;
		} else {
			tax = (salary - 4500.0) * 0.28 + firstRange + secondRange;
		}

		if (tax > 0.0) {
			System.out.printf("R$ %.2f\n", tax);
		} else {
			System.out.println("Isento");
		}

		sc.close();
	}
}