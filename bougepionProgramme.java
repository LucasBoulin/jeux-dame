import java.util.Scanner;

public class bougepionProgramme {
        public static void bougepion(int Plateau[][], int tour ){
        Scanner sc = new Scanner(System.in);
        int pionligne = 0, pioncolonne = 0, colonejouer = 0, lignejouer = 0;
       
        System.out.println("entrer le pion que vous jouer : ");

        System.out.println("premier chiffre = ligne");
        pionligne = sc.nextInt();
        verifierSiNegatifProgramme.verifierSiNegatif(pionligne);

        System.out.println("deuxieme chiffre = colonne");
        pioncolonne =  sc.nextInt();
        verifierSiNegatifProgramme.verifierSiNegatif(pioncolonne);

    

        if (tour == 1) {
            int pion = Plateau[pionligne][pioncolonne];
            
            while (pion != 1 || pion != 11) {
                System.out.println("Réessayer, Tour aux noirs");
                System.out.println("entrer le pion que vous jouer : ");

                System.out.println("premier chiffre = ligne");
                pionligne = sc.nextInt();
                verifierSiNegatifProgramme.verifierSiNegatif(pionligne);

                System.out.println("deuxieme chiffre = colonne");
                pioncolonne = sc.nextInt();
                verifierSiNegatifProgramme.verifierSiNegatif(pioncolonne);
                pion = Plateau[pionligne][pioncolonne];
            }


            System.out.println("entrer oû vous voulez jouer");

            System.out.println("premier chiffre = ligne");
            lignejouer = sc.nextInt();
            verifierSiNegatifProgramme.verifierSiNegatif(lignejouer);

            System.out.println("deuxieme chiffre = colonne");
            colonejouer = sc.nextInt();
            verifierSiNegatifProgramme.verifierSiNegatif(colonejouer);

            if  ( verificationPiondessusProframme.verificationPiondessu(Plateau, lignejouer, colonejouer, 1)== true || verificationPiondessusProframme.verificationPiondessu(Plateau, lignejouer, colonejouer, 11)== true)  {
                System.out.println("Erreur, vous ne pouvez pas jouer sur un pion de votre couleur");
                
                bougepionProgramme.bougepion(Plateau, 1 );
                return;

            }

           BougerPionNoirProgramme.bougerPionNoir(Plateau, pionligne, pioncolonne, lignejouer, colonejouer);
            tour = 2;
            dameProgramme.dameVerification(Plateau, lignejouer, colonejouer, tour);
            
        }
        else if (tour == 2) {
            int pion = Plateau[pionligne][pioncolonne];
            
            while (pion != 2 || pion != 22) {
                System.out.println("Réessayer, Tour aux blancs");

                System.out.println("premier chiffre = ligne");
                pionligne = sc.nextInt();
                verifierSiNegatifProgramme.verifierSiNegatif(pionligne);

                System.out.println("deuxieme chiffre = colonne");
                pioncolonne = sc.nextInt();
                verifierSiNegatifProgramme.verifierSiNegatif(pioncolonne);
                pion = Plateau[pionligne][pioncolonne];
            }


            System.out.println("entrer oû vous voulez jouer");

            System.out.println("premier chiffre = ligne");
            lignejouer = sc.nextInt();
            verifierSiNegatifProgramme.verifierSiNegatif(lignejouer);

            System.out.println("deuxieme chiffre = colonne");
            colonejouer = sc.nextInt();
            verifierSiNegatifProgramme.verifierSiNegatif(colonejouer);

             if  ( verificationPiondessusProframme.verificationPiondessu(Plateau, lignejouer, colonejouer, 2)== true || verificationPiondessusProframme.verificationPiondessu(Plateau, lignejouer, colonejouer, 22)== true)  {
                System.out.println("Erreur, vous ne pouvez pas jouer sur un pion de votre couleur");
                
                bougepionProgramme.bougepion(Plateau, 1 );
                return;


            }

            BougerPionBlancProgramme.bougerPionblanc(Plateau, pionligne, pioncolonne, lignejouer, colonejouer); 
            tour = 1;
            dameProgramme.dameVerification(Plateau, lignejouer, colonejouer, tour);

        }
        
    

    }
}
