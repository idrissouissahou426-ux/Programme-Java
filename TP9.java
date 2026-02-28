import java.util.Scanner;
public class TP9{
	public static void main(String[] args){
		//Création de l'objet Scannerpour lire les entrées clavier
		Scanner input = new Scanner(System.in);
		// Demande de l'age
		System.out.print("Entrez votre age : ");
		int age = input.nextInt();
		// Vérification de la majorité
		if (age >= 18){
			System.out.println("Vous êtes majeur.");
		} else {
			System.out.println("Vous êtes mineur.");
		}
		// Fermeture du scanner
		input.close();
	}
}