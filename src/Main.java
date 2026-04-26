import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Générer un nombre aléatoire entre 1 et 100
        Random random = new Random();
        int nombreSecret = random.nextInt(100) + 1;

        // Préparer la lecture de l'entrée utilisateur
        Scanner scanner = new Scanner(System.in);

        int essais = 0;
        boolean gagne = false;

        System.out.println("=== Jeu de Devinettes ===");
        System.out.println("Devinez le nombre entre 1 et 100. Vous avez 10 essais !");

        // Boucle de jeu
        while (essais < 10) {
            System.out.print("Votre essai : ");
            int devine = scanner.nextInt();
            essais++;

            if (devine < nombreSecret) {
                System.out.println("Trop petit ! (" + (10 - essais) + " essais restants)");
            } else if (devine > nombreSecret) {
                System.out.println("Trop grand ! (" + (10 - essais) + " essais restants)");
            } else {
                // Bonne réponse !
                gagne = true;
                break;
            }
        }

        // Résultat final
        if (gagne) {
            System.out.println("🎉 Bravo ! Vous avez gagné en " + essais + " essais !");
        } else {
            System.out.println("😢 Perdu ! Le nombre était : " + nombreSecret);
        }

        scanner.close();
    }
}