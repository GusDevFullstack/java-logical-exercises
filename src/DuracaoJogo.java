import java.util.Locale;
import java.util.Scanner;

public class DuracaoJogo {
	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int start = sc.nextInt();
		int end = sc.nextInt();
		int gameLastingTime;
		
		if (start < end) {
			gameLastingTime = end - start;
		} else 
			gameLastingTime = (24 - start) + end;
		
		System.out.printf("O JOGO DUROU %d HORA(S)", gameLastingTime);

		sc.close();
	}
}