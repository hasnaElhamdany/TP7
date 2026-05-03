package TP7;
public class GestionPaiement {
    public static double effectuerPaiement(double montant, double solde) {
        if (montant <= 0) {
            throw new IllegalArgumentException("Erreur : Le montant doit être supérieur à zéro !");
        }
        if (montant > solde) {
            throw new IllegalArgumentException("Erreur : Solde insuffisant ! Solde actuel : " + solde);
        }
        return solde - montant;
    }
    public static void main(String[] args) {
        double solde = 1000.0;
        System.out.println("========== PARTIE 1 ==========");
        try {
            double nouveauSolde = effectuerPaiement(1500, solde);
            System.out.println("Paiement réussi : " + nouveauSolde);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Fin de la transaction\n");
        }
        try {
            double nouveauSolde = effectuerPaiement(-50, solde);
            System.out.println("Paiement réussi : " + nouveauSolde);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Fin de la transaction\n");
        }
        try {
            double nouveauSolde = effectuerPaiement(500, solde);
            System.out.println("Paiement réussi : " + nouveauSolde);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Fin de la transaction\n");
        }
        System.out.println("========== PARTIE 2 ==========");
        System.out.println("Test '200' : " + GestionLocale.lireMontant("200"));
        System.out.println("Test '-50' : " + GestionLocale.lireMontant("-50"));
        System.out.println("Test 'abc' : " + GestionLocale.lireMontant("abc"));
        
        System.out.println("\n========== PARTIE 3 ==========");
        
        try {
            double m = GestionPropagation.lireMontantAvecThrows("300");
            System.out.println("Montant lu (300) : " + m);
        } catch (NumberFormatException e) {
            System.out.println("Erreur : Format invalide !");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        
        try {
            double m = GestionPropagation.lireMontantAvecThrows("-100");
            System.out.println("Montant lu (-100) : " + m);
        } catch (NumberFormatException e) {
            System.out.println("Erreur : Format invalide !");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        
        try {
            double m = GestionPropagation.lireMontantAvecThrows("xyz");
            System.out.println("Montant lu (xyz) : " + m);
        } catch (NumberFormatException e) {
            System.out.println("Erreur : Format invalide ! ('xyz' n'est pas un nombre)");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("\n========== PARTIE 4 ==========");
        
        double[] transactions = {100.0, 200.0, 300.0, 400.0};
        
        try {
            double valeur = lireTransaction.lireTransaction(transactions, 2);
            System.out.println("Transaction index 2 : " + valeur);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erreur : Index hors limites !");
        } catch (NullPointerException e) {
            System.out.println("Erreur : Tableau null !");
        }
        try {
            double valeur = lireTransaction.lireTransaction(transactions, 10);
            System.out.println("Transaction index 10 : " + valeur);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erreur : Index hors limites ! (taille = " + transactions.length + ")");
        } catch (NullPointerException e) {
            System.out.println("Erreur : Tableau null !");
        }
        try {
            double[] tabNull = null;
            double valeur = lireTransaction.lireTransaction(tabNull, 0);
            System.out.println("Valeur : " + valeur);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erreur : Index hors limites !");
        } catch (NullPointerException e) {
            System.out.println("Erreur : Tableau null !");
        }
    }
}


