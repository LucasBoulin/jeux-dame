public class BougerPionNoirProgramme {
    public static void bougerPionNoir(int Plateau[][], int pionlignejouer, int pioncolonnejouer, int lignejouer, int colonejouer) {
        
        if(lignejouer == 9 && colonejouer == 9){ // verifie si il est en 9 9 si 9 9 alors il verifie que si il y a un 1 sur le 8 8 pour pas que le
            if(Plateau[lignejouer-1][colonejouer-1] == 1){
                Plateau[lignejouer][colonejouer] = 1 ;
                Plateau[pionlignejouer][pioncolonnejouer] = 0 ;
            }
            else {
                System.out.println("ERREUR");
                bougepionProgramme.bougepion(Plateau, 1 );
            }
        }
        else if (colonejouer == 0 ){
            if(Plateau[lignejouer-1][colonejouer+1] == 1 ){
                Plateau[lignejouer][colonejouer] = 1 ;
                Plateau[pionlignejouer][pioncolonnejouer] = 0 ;
            }
            else {
                System.out.println("ERREUR");
                bougepionProgramme.bougepion(Plateau, 1 );
            }

        }
        else if(pioncolonnejouer == 9){
            if(Plateau[lignejouer-1][colonejouer-1]== 1){
                Plateau[lignejouer][colonejouer] = 1 ;
                Plateau[pionlignejouer][pioncolonnejouer] = 0 ;
            }
            else {
                System.out.println("ERREUR");
                bougepionProgramme.bougepion(Plateau, 1 );

            }

        }
        

        else if((lignejouer == 0 && colonejouer == 0)|| pioncolonnejouer == 0){
            if(Plateau[pionlignejouer+1][pioncolonnejouer+1] == 1){
                Plateau[lignejouer][colonejouer] = 1 ;
                Plateau[pionlignejouer][pioncolonnejouer] = 0 ;
            }
            else {
                System.out.println("ERREUR");
                bougepionProgramme.bougepion(Plateau, 1 );
            }
        }
        else if (lignejouer == 0) {
            if(Plateau[pionlignejouer+1][pioncolonnejouer+1] == 1 || Plateau[pionlignejouer+1][pioncolonnejouer-1] == 1){
                Plateau[lignejouer][colonejouer] = 1 ;
                Plateau[pionlignejouer][pioncolonnejouer] = 0 ;
            }
            else {
                System.out.println("ERREUR");
                bougepionProgramme.bougepion(Plateau, 1 );
            }
        }
        else if (Plateau[lignejouer-1][colonejouer-1] == 1 ||Plateau[lignejouer-1][colonejouer+1] == 1 ){
            if ((colonejouer+1 == pioncolonnejouer || colonejouer - 1 == pioncolonnejouer) && pionlignejouer == lignejouer-1  ){
                Plateau[lignejouer][colonejouer] = 1 ;
                Plateau[pionlignejouer][pioncolonnejouer] = 0 ;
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
