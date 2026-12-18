public class afficherPlateauProgramme {
    // affiche le plateau de jeu de dame
    public static final String RESET = "\u001B[0m";
   public static final String brown = "\u001B[48;5;94m";
    public static final String beige = "\u001B[48;5;137m";
    public static final String noir = "\u001B[0m";
    public static final String blanc = "\u001B[97m";
    public static final String bleu = "\u001B[34m";

    public static void affichagePlateau(int Plateau[][]) {

        System.out.print("   ");
        for (int i = 0 ; i < Plateau.length ; i++ ) {

            System.out.print(" " + i+" ");
        }
        System.out.println();
        for (int ligne = 0; ligne < Plateau.length; ligne++) {

            System.out.print(ligne+"  ");

            for (int colonne = 0; colonne < Plateau[ligne].length; colonne++) {
                
                if (Plateau[ligne][colonne] == 1 ) { // si il voit un piont avec 1 il le nais en noir
                     System.out.print(brown + Plateau[ligne][colonne] + "  " + RESET);

                } else if (Plateau[ligne][colonne] == 2 ) { // si il voit un piont avec 2 il le nais en blanc
                    System.out.print(brown + Plateau[ligne][colonne] + "  " + RESET);

                } else if (Plateau[ligne][colonne] == 11) { // si il voit un piont avec 11 il le nais en noir
                    System.out.print(brown + Plateau[ligne][colonne] + " " + RESET);

                }
                else if (Plateau[ligne][colonne] == 22) { 
                    System.out.print(brown + Plateau[ligne][colonne] + " " + RESET);
                }
                 else if (ligne % 2 == 0) {
                    
                    if (colonne % 2 == 0) {

                        System.out.print(brown + "   " + RESET);

                    } else {
                        System.out.print(beige + "   " + RESET);
                    }

                } else {
                    if (colonne % 2 == 0) {
                        System.out.print(beige + "   " + RESET);

                    } else {
                        System.out.print(brown + "   " + RESET);
                    }
                }
                if (Plateau[ligne][colonne] == 0) {
                }
            }

            System.out.println();

        }

    }
}
