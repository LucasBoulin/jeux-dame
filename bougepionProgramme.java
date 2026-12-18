import java.util.Scanner;

public class bougepionProgramme {
        public static void bougepion(int Plateau[][], int tour ){
        Scanner sc = new Scanner(System.in);
        int ligneDepart , colonneDepart, colonneArrivee, ligneArrivee;
       
        System.out.println("entrer le pion que vous jouer : ");

        System.out.println("premier chiffre = ligne");
        ligneDepart = sc.nextInt();
        verifierSiNegatifProgramme.verifierSiNegatif(ligneDepart);

        System.out.println("deuxieme chiffre = colonne");
        colonneDepart =  sc.nextInt();
        verifierSiNegatifProgramme.verifierSiNegatif(colonneDepart);

    

        if (tour == 1) {
            int pion = Plateau[ligneDepart][colonneDepart];
            
            while (pion != 1 || pion != 11) {
                System.out.println("Réessayer, Tour aux noirs");
                System.out.println("entrer le pion que vous jouer : ");

                System.out.println("premier chiffre = ligne");
                ligneDepart = sc.nextInt();
                verifierSiNegatifProgramme.verifierSiNegatif(ligneDepart);

                System.out.println("deuxieme chiffre = colonne");
                colonneDepart = sc.nextInt();
                verifierSiNegatifProgramme.verifierSiNegatif(colonneDepart);
                pion = Plateau[ligneDepart][colonneDepart];
            }


            System.out.println("entrer oû vous voulez jouer");

            System.out.println("premier chiffre = ligne");
            ligneArrivee = sc.nextInt();
            verifierSiNegatifProgramme.verifierSiNegatif(ligneArrivee);

            System.out.println("deuxieme chiffre = colonne");
            colonneArrivee = sc.nextInt();
            verifierSiNegatifProgramme.verifierSiNegatif(colonneArrivee);

            if  ( verificationPiondessusProframme.verificationPiondessu(Plateau, ligneArrivee, colonneArrivee, 1)== true || verificationPiondessusProframme.verificationPiondessu(Plateau, ligneArrivee, colonneArrivee, 11)== true)  {
                System.out.println("Erreur, vous ne pouvez pas jouer sur un pion de votre couleur");
                
                bougepionProgramme.bougepion(Plateau, 1 );
                return;

            }

           BougerPionNoirProgramme.bougerPionNoir(Plateau, ligneDepart, colonneDepart, ligneArrivee, colonneArrivee);
            tour = 2;
            dameProgramme.dameVerification(Plateau, ligneArrivee, colonneArrivee, tour);
            
        }
        else if (tour == 2) {
            int pion = Plateau[ligneDepart][colonneDepart];
            
            while (pion != 2 || pion != 22) {
                System.out.println("Réessayer, Tour aux blancs");

                System.out.println("premier chiffre = ligne");
                ligneDepart = sc.nextInt();
                verifierSiNegatifProgramme.verifierSiNegatif(ligneDepart);

                System.out.println("deuxieme chiffre = colonne");
                colonneDepart = sc.nextInt();
                verifierSiNegatifProgramme.verifierSiNegatif(colonneDepart);
                pion = Plateau[ligneDepart][colonneDepart];
            }


            System.out.println("entrer oû vous voulez jouer");

            System.out.println("premier chiffre = ligne");
            ligneArrivee = sc.nextInt();
            verifierSiNegatifProgramme.verifierSiNegatif(ligneArrivee);

            System.out.println("deuxieme chiffre = colonne");
            colonneArrivee = sc.nextInt();
            verifierSiNegatifProgramme.verifierSiNegatif(colonneArrivee);

             if  ( verificationPiondessusProframme.verificationPiondessu(Plateau, ligneArrivee, colonneArrivee, 2)== true || verificationPiondessusProframme.verificationPiondessu(Plateau, ligneArrivee, colonneArrivee, 22)== true)  {
                System.out.println("Erreur, vous ne pouvez pas jouer sur un pion de votre couleur");
                
                bougepionProgramme.bougepion(Plateau, 1 );
                return;


            }

            BougerPionBlancProgramme.bougerPionblanc(Plateau, ligneDepart, colonneDepart, ligneArrivee, colonneArrivee); 
            tour = 1;
            dameProgramme.dameVerification(Plateau, ligneArrivee, colonneArrivee, tour);

        }
        
    

    }
}
