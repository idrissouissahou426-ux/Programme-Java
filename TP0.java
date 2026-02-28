import java.util.Scanner;
public class TP0{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Entrez le premier nombre : ");
		double nombre1 = input.nextDouble();
		System.out.print("Entrez le deuxième nombre : ");
		double nombre2 = input.nextDouble();
		System.out.print("Entrez une opération (+, -, *, /) : ");
		char operation = input.next().charAt(0);
		double resultat;
		switch (operation) {
			case '+':
			resultat = nombre1 + nombre2;
			System.out.println("Résultat : " + resultat);
			break;
			case '-':
			resultat = nombre1 - nombre2;
			System.out.println("Résultat : " + resultat);
			break;
			case '*':
			resultat = nombre1 * nombre2;
			System.out.println("Résultat : " + resultat);
			break;
			case '/':
			if (nombre2 != 0){
				resultat = nombre1 / nombre2;
				System.out.println("Résultat : " + resultat);
			} else {
				System.out.println("Erreur : division par Zéro !");
			}
			break;
			default:
			System.out.println("opération invalide !");
		}
		input.close();
	}
}
		