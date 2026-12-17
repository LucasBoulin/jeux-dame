public class gagnerProgramme {
    public static int gagner(int Plateau[][]){
       
        int gagnerNoir = 1;
        int gagnerBlanc = 2;

        for (int ligne = 0; ligne < Plateau.length; ligne++) {
            for (int colonne = 0; colonne < Plateau[ligne].length; colonne++) {
                if (Plateau[ligne][colonne] == 1|| Plateau[ligne][colonne] == 11) {
                  gagnerBlanc = 0;
                }
              

                if (Plateau[ligne][colonne] == 2|| Plateau[ligne][colonne] == 22 ) {
                     gagnerNoir = 0;
                }
                
            }
        }
       if (gagnerNoir == 1) {
            return 1; // Victoire des noirs
        } else if (gagnerBlanc == 2) {
            return 2; // Victoire des blancs
        } else {
            return 0; // Partie toujours en cours
        }
    }
}
