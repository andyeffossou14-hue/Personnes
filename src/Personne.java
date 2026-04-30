public class Personne {
    // 1. Attributs
    // nbInstances est statique
    public static int nbInstances = 0;

    // nbLocal est non-statique
    public int nbLocal = 0;

    // 2. Constructeur
    public Personne() {
        nbInstances++;
        nbLocal++;
    }

    // 3. Méthode principale pour tester le code
    public static void main(String[] args) {
        // Création de 4 instances comme demandé dans l'exercice
        Personne personne1 = new Personne();
        Personne personne2 = new Personne();
        Personne personne3 = new Personne();
        Personne personne4 = new Personne();
        // Affichage du résultat attendu pour la question 9
        System.out.println("Résultat : (" + personne4.nbLocal + "," + Personne.nbInstances + ")");
    }

}
