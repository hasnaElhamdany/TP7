package TP7;

public class GestionLocale {
    public static double lireMontant(String valeur) {
        try {
            double montant = Double.parseDouble(valeur);
            if (montant < 0) {
                throw new IllegalArgumentException("Erreur : Le montant ne peut pas être négatif !");
            }
            return montant;
        } catch (NumberFormatException e) {
            System.out.println("Erreur de format : '" + valeur + "' n'est pas un nombre valide.");
            return 0.0;
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return 0.0;
        }
    }
}