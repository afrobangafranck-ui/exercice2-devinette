void main() {

    Scanner scanner = new Scanner(System.in);
    Random random = new Random();

    int secretNumber = random.nextInt(100) + 1; // 1 à 100
    int attempts = 0;
    int maxAttempts = 10;

    IO.println("=== Jeu de Devinette ===");
    IO.println("Devinez un nombre entre 1 et 100");

    while (attempts < maxAttempts) {
        IO.print("Essai " + (attempts + 1) + " : ");
        int guess = scanner.nextInt();

        attempts++;

        if (guess == secretNumber) {
            IO.println("Bravo ! Tu as trouvé le nombre !");
            break;
        } else if (guess < secretNumber) {
            IO.println("Trop petit !");
        } else {
            IO.println("Trop grand !");
        }

        if (attempts == maxAttempts) {
            IO.println("Perdu ! Le nombre était : " + secretNumber);
        }
    }

    scanner.close();
}