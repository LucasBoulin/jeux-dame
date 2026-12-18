public class dameProgramme {

    public static void dameVerification (int Plateau[][], int lignejouer, int colonejouer,int tour) {
        
        if ( lignejouer == 9 && tour == 1) {
            Plateau[lignejouer][colonejouer] = 11;
        }
        else if (lignejouer == 0 && tour == 2) {
            Plateau[lignejouer][colonejouer] = 22;
        }
        
    }

    public static boolean dameDeplacementautorise (int Plateau[][], int ligneDepart, int colonneDepart, int ligneArrivee, int colonneArrivee) {

        //TODO : vérifier qu'on est sur un diagonale ou une ligne
        boolean colonne = false ;

        if (ligneDepart +colonneDepart  == ligneArrivee + colonneArrivee) {
            colonne = true;
        }
       


        int directionLigne , directionColonne; // valeurs : -1, 0, 1
        if (ligneDepart < ligneArrivee) {
            directionLigne = 1;
        } else if (ligneDepart > ligneArrivee) {
            directionLigne = -1;
        } else {
            directionLigne = 0;
        }

        if (colonneDepart < colonneArrivee) {
            directionColonne = 1;
        } else if (colonneDepart > colonneArrivee) {
            directionColonne = -1;
        } else {
            directionColonne = 0;
        }


        //TODO : vérifier que la voie est libre (pas de pion sur le chemin)
        while 
        



        int possiblecolonne = colonneDepart;
        int possibleligne = ligneDepart;
        if (Plateau[ligneDepart][colonneDepart] == 11 || Plateau[ligneDepart][colonneDepart] == 22) {
            for (int i =0; possiblecolonne !=0 || possibleligne !=0; i++) {
                possiblecolonne--;
                possibleligne--;
                if (Plateau[ligneArrivee][colonneArrivee] == Plateau[ligneDepart-i][colonneDepart-i] ) {
                    return true;
                }
               
            }
            for (int i =0; possiblecolonne !=9 || possibleligne !=0; i++) {
                possiblecolonne++;
                possibleligne--;
                if (Plateau[ligneArrivee][colonneArrivee] == Plateau[ligneDepart-i][colonneDepart+i] ) {
                    return true;
                }
            }
            for (int i =0; possiblecolonne !=0 || possibleligne !=9; i++) {
                possiblecolonne--;
                possibleligne++;
                if (Plateau[ligneArrivee][colonneArrivee] == Plateau[ligneDepart+i][colonneDepart-i] ) {
                    return true;        
                }
            }

            for (int i =0; possiblecolonne !=9 || possibleligne !=9; i++) {
                possiblecolonne++;
                possibleligne++;
                if (Plateau[ligneArrivee][colonneArrivee] == Plateau[ligneDepart+i][colonneDepart+i] ) {
                    return true;
                }
            }

        }

       return false;
    }

    public static void dameDeplacement (int Plateau[][], int pionlignejouer, int pioncolonnejouer, int lignejouer, int colonejouer) {
        if (dameDeplacementautorise(Plateau, pionlignejouer, pioncolonnejouer, lignejouer, colonejouer) == true) {
            Plateau[lignejouer][colonejouer] = Plateau[pionlignejouer][pioncolonnejouer];
            Plateau[pionlignejouer][pioncolonnejouer] = 0;
        }
        else {
            System.out.println("Déplacement impossible, vous devez jouer sur une case vide et en diagonale");
        }

    }

}
