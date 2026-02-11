import java.util.Locale;
import java.util.Scanner;

public class Multiplus {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int A = sc.nextInt();
		int B = sc.nextInt();
		
		String result = (A % B == 0 || B % A == 0) ? "Sao Multiplos" : "Nao sao Multiplos";
		
		System.out.println(result);
		
		sc.close();
	}
}
