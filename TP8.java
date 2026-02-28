import java.util.Scanner;
public class TP8{
	public static void main(String[] args){
		// Création d'un objet Scanner pour lire les entrées clavier 
		Scanner input = new Scanner(System.in);
		//Demande du nom, prénom et age 
		System.out.println("Entrez votre nom : ");
		String nom = input.nextLine();
		System.out.println("Entrez votre prenom : ");
		String prenom = input.nextLine();
		System.out.println("Entrez votre age : ");
		int age = input.nextInt();
		// Affichage du message de bienvenue 
		System.out.println("Bienvenue " + prenom + " " + nom + " !");
		System.out.println("Vous avez " + age + " ans.");
		// Fermeture du scanner 
		input.close();
	}
}
		