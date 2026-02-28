import java.util.Scanner;
public class TP3{
	public static void main(String[] args){
		Scanner clavier = new Scanner(System.in);
		// Lecture des deux entiers 
		System.out.println("Entrez le premier nombre : ");
		int a = clavier.nextInt();
		System.out.println("Entrez le deuxième nombre : ");
		int b = clavier.nextInt();
		// comparaison pour trouver le plus petit
		int plusPetit;
		if (a < b){
			plusPetit = a;
		} else {
			plusPetit = b;
		}
		// Affichage du résultat
		System.out.println("Le plus petit nombre est : " + plusPetit);
		clavier.close();
	}
}