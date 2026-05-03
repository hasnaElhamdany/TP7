package TP7;
	public class GestionPropagation {
	    public static double lireMontantAvecThrows(String valeur) 
	            throws NumberFormatException, IllegalArgumentException {
	        double montant = Double.parseDouble(valeur);
	        if (montant < 0) {
	            throw new IllegalArgumentException("Montant négatif interdit");
	        }
	        return montant;
	    }
}
