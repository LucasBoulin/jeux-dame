import java.util.Scanner;

public class bougepionProgramme {
        public static void bougepion(int Plateau[][], int tour ){
        Scanner sc = new Scanner(System.in);
        int pionligne, pioncolonne, colonejouer, lignejouer;

        System.out.println("entrer le pion que vous jouer : ");

        System.out.println("premier chiffre = ligne");
        pionligne = sc.nextInt();
        verifierSiNegatifProgramme.verifierSiNegatif(pionligne);

        System.out.println("deuxieme chiffre = colonne");
        pioncolonne =  sc.nextInt();
        verifierSiNegatifProgramme.verifierSiNegatif(pioncolonne);

        if (Plateau[pionligne][pioncolonne] == 1 || Plateau[pionligne][pioncolonne] == 2) {
            
        }

        

        if (tour == 1) {
            int pion = Plateau[pionligne][pioncolonne];
            System.out.println(pion);
            while (pion != 1) {
                System.out.println("Réessayer, Tour aux noirs");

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

            while  ( Plateau[pionligne][pioncolonne] == 1) {
                System.out.println("Erreur, vous ne pouvez pas jouer sur un pion de votre couleur");
                System.out.println("entrer oû vous voulez jouer");

                System.out.println("premier chiffre = ligne");
                lignejouer = sc.nextInt();
                verifierSiNegatifProgramme.verifierSiNegatif(lignejouer);

                System.out.println("deuxieme chiffre = colonne");
                colonejouer = sc.nextInt();
                verifierSiNegatifProgramme.verifierSiNegatif(colonejouer);


            }
           BougerPionNoirProgramme.bougerPionNoir(Plateau, pionligne, pioncolonne, lignejouer, colonejouer);
            tour = 2;
            
        }
        else if (tour == 2) {
            int pion = Plateau[pionligne][pioncolonne];
            System.out.println(pion);
            while (pion != 2) {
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

             while  ( Plateau[pionligne][pioncolonne] == 2) {
                System.out.println("Erreur, vous ne pouvez pas jouer sur un pion de votre couleur");
                System.out.println("entrer oû vous voulez jouer");

                System.out.println("premier chiffre = ligne");
                lignejouer = sc.nextInt();
                verifierSiNegatifProgramme.verifierSiNegatif(lignejouer);

                System.out.println("deuxieme chiffre = colonne");
                colonejouer = sc.nextInt();
                verifierSiNegatifProgramme.verifierSiNegatif(colonejouer);


            }
            BougerPionBlancProgramme.bougerPionblanc(Plateau, pionligne, pioncolonne, lignejouer, colonejouer); 
            tour = 1;

        }
        
    

    }
}
