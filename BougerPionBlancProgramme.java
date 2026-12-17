public class BougerPionBlancProgramme {

    public static void bougerPionblanc(int Plateau[][], int pionlignejouer, int pioncolonnejouer, int lignejouer, int colonejouer) {

        if(lignejouer == 9 && colonejouer == 9){ // verifie si il est en 9 9 si 9 9 alors il verifie que si il y a un 1 sur le 8 8 pour pas que le
            if(Plateau[lignejouer-1][colonejouer-1] == 2){
                Plateau[lignejouer][colonejouer] = 2 ;
                Plateau[pionlignejouer][pioncolonnejouer] = 0 ;
            }
            else {
                System.out.println("ERREUR 5 ");
                bougepionProgramme.bougepion(Plateau, 2 );
            }
        }
        else if(lignejouer == 0 && colonejouer == 0){
            if(Plateau[pionlignejouer+1][pioncolonnejouer+1] == 2){
                Plateau[lignejouer][colonejouer] = 2 ;
                Plateau[pionlignejouer][pioncolonnejouer] = 0 ;
            }
            else {
                System.out.println("ERREUR 4 ");
                bougepionProgramme.bougepion(Plateau, 2 );
            }
        }
        else if (lignejouer == 0) {
            if(Plateau[pionlignejouer+1][pioncolonnejouer+1] == 2 || Plateau[pionlignejouer+1][pioncolonnejouer-1] == 2){
                Plateau[lignejouer][colonejouer] = 2 ;
                Plateau[pionlignejouer][pioncolonnejouer] = 0 ;
            }
            else {
                System.out.println("ERREUR 3 ");
                bougepionProgramme.bougepion(Plateau, 2 );
            }
        }
        else if (Plateau[lignejouer+1][colonejouer-1] == 2 ||Plateau[lignejouer+1][colonejouer+1] == 2 ){
             if ((colonejouer + 1 == pioncolonnejouer || colonejouer - 1 == pioncolonnejouer) && pionlignejouer == lignejouer + 1){
                Plateau[lignejouer][colonejouer] = 2 ;
                Plateau[pionlignejouer][pioncolonnejouer] = 0 ;
            }
            else {
                System.out.println("ERREUR 1 ");
                bougepionProgramme.bougepion(Plateau, 2 );
            }



        }
        else{
            System.out.println("ERREUR 2 ");
            bougepionProgramme.bougepion(Plateau, 2 );

        }

    }
    
}
