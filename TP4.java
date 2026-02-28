import java.util.Scanner;
public class TP4{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Entrez un nombre entier : ");
		int n = input.nextInt();
		long factoriel = 1;//on utilise 'long'pour éviter le dépassement
		for (int i = 1; i <= n; i++){
			factoriel *= i;
		}
		System.out.println("Le factoriel de " + n + " est : " + factoriel);
		input.close();
	}
}