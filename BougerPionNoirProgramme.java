public class BougerPionNoirProgramme {
    public static void bougerPionNoir(int Plateau[][], int ligneDepart, int colonneDepart, int ligneArrivee, int colonneArrivee) {
        
        if(ligneArrivee == 9 && colonneArrivee == 9){ // verifie si il est en 9 9 si 9 9 alors il verifie que si il y a un 1 sur le 8 8 pour pas que le
            if(Plateau[ligneArrivee-1][colonneArrivee-1] == 1){
                Plateau[ligneArrivee][colonneArrivee] = 1 ;
                Plateau[ligneDepart][colonneDepart] = 0 ;
            }
            else {
                System.out.println("ERREUR");
                bougepionProgramme.bougepion(Plateau, 1 );
            }
        }
        else if (colonneArrivee == 0 ){
            if(Plateau[ligneArrivee-1][colonneArrivee+1] == 1 ){
                Plateau[ligneArrivee][colonneArrivee] = 1 ;
                Plateau[ligneDepart][colonneDepart] = 0 ;
            }
            else {
                System.out.println("ERREUR");
                bougepionProgramme.bougepion(Plateau, 1 );
            }

        }
        else if(colonneDepart == 9){
            if(Plateau[ligneArrivee-1][colonneArrivee-1]== 1){
                Plateau[ligneArrivee][colonneArrivee] = 1 ;
                Plateau[ligneDepart][colonneDepart] = 0 ;
            }
            else {
                System.out.println("ERREUR");
                bougepionProgramme.bougepion(Plateau, 1 );

            }

        }
        

        else if((ligneArrivee == 0 && colonneArrivee == 0)|| colonneDepart == 0){
            if(Plateau[ligneDepart+1][colonneDepart+1] == 1){
                Plateau[ligneArrivee][colonneArrivee] = 1 ;
                Plateau[ligneDepart][colonneDepart] = 0 ;
            }
            else {
                System.out.println("ERREUR");
                bougepionProgramme.bougepion(Plateau, 1 );
            }
        }
        else if (ligneArrivee == 0) {
            if(Plateau[ligneDepart+1][colonneDepart+1] == 1 || Plateau[ligneDepart+1][colonneDepart-1] == 1){
                Plateau[ligneArrivee][colonneArrivee] = 1 ;
                Plateau[ligneDepart][colonneDepart] = 0 ;
            }
            else {
                System.out.println("ERREUR");
                bougepionProgramme.bougepion(Plateau, 1 );
            }
        }
        else if (Plateau[ligneArrivee-1][colonneArrivee-1] == 1 ||Plateau[ligneArrivee-1][colonneArrivee+1] == 1 ){
            if ((colonneArrivee+1 == colonneDepart || colonneArrivee - 1 == colonneDepart) && ligneDepart == ligneArrivee-1  ){
                Plateau[ligneArrivee][colonneArrivee] = 1 ;
                Plateau[ligneDepart][colonneDepart] = 0 ;
            }
            else {
                System.out.println("ERREUR");
                bougepionProgramme.bougepion(Plateau, 1 );
            }



        }
        else {
            System.out.println("ERREUR");
        }
    }
    
}
