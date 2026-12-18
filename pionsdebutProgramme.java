public class pionsdebutProgramme {
    //pour faire la couleur des pions on a mis les chiffres

    // sert a placer les pions noir noté 1 au début
    public static void pionsdebut(int Plateau[][]) {
        for (int ligne = 0; ligne < 4; ligne++) {
            for (int colonne = 0; colonne < Plateau[ligne].length; colonne++) {
                if (ligne % 2 == 0) {
                    if (colonne % 2 == 0) {
                        Plateau[ligne][colonne] = 11;
                    }

                } else {
                    if (colonne % 2 != 0) {
                        Plateau[ligne][colonne] = 11;
                    }
                }

            }

        }
// sert a placer les pions blanc noté 2 au début
        for (int ligne = 6; ligne < 10; ligne++) {
            for (int colonne = 0; colonne < Plateau[ligne].length; colonne++) {
                if (ligne % 2 == 0) {
                    if (colonne % 2 == 0) {
                        Plateau[ligne][colonne] = 22;
                    }

                } else {
                    if (colonne % 2 != 0) {
                        Plateau[ligne][colonne] = 22;
                    }
                }

            }

        }
    }
    
}
