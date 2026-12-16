import java.util.Scanner;

public class Main {
    public static final String RESET = "\u001B[0m";
    public static final String brown = "\u001B[38;5;94m";
    public static final String beige = "\u001B[38;5;137m";
    public static final String noir = "\u001B[0m";
    public static final String blanc = "\u001B[97m";
    public static final String bleu = "\u001B[34m";

    public static void main(String[] args) {
        int Plateau[][];
        int tour = 1 ;
        Plateau = new int[10][10];

        System.out.println("------------------------------");
        System.out.println("Le jeu de dames français ");
        System.out.println("si 1 = pions bleu  et si 11 = dame noir ");
        System.out.println("si 2 = pions blanc et si 22 = dame blanc ");
        System.out.println("------------------------------");
        pionsdebut(Plateau);
        affichagePlateau(Plateau);

        while (gagner(Plateau) == 0) {
            bougepion(Plateau, tour);
            affichagePlateau(Plateau);

            // On alterne le tour entre 1 (noirs) et 2 (blancs)
            if (tour == 1) {
                tour = 2;
            } else {
                tour = 1;
            }
        }

       
        switch (gagner(Plateau)) {
            case 1:
                System.out.println("Les noirs ont gagné !");
                break;
            case 2:
                System.out.println("Les blancs ont gagné !");
                break;
        }


    }

// affiche le plateau de jeu de dame
    public static void affichagePlateau(int Plateau[][]) {

        System.out.print("   ");
        for (int i = 0 ; i < Plateau.length ; i++ ) {

            System.out.print(i+"  ");
        }
        System.out.println();
        for (int ligne = 0; ligne < Plateau.length; ligne++) {

            System.out.print(ligne+"  ");

            for (int colonne = 0; colonne < Plateau[ligne].length; colonne++) {
                
                if (Plateau[ligne][colonne] == 1) { // si il voit un piont avec 1 il le nais en noir
                    System.out.print(bleu + Plateau[ligne][colonne] + "  " + RESET);

                } else if (Plateau[ligne][colonne] == 2) { // si il voit un piont avec 2 il le nais en blanc
                    System.out.print(blanc + Plateau[ligne][colonne] + "  " + RESET);

                } else if (ligne % 2 == 0) {

                    if (colonne % 2 == 0) {

                        System.out.print(brown + Plateau[ligne][colonne] + "  " + RESET);

                    } else {
                        System.out.print(beige + Plateau[ligne][colonne] + "  " + RESET);
                    }

                } else {
                    if (colonne % 2 == 0) {
                        System.out.print(beige + Plateau[ligne][colonne] + "  " + RESET);

                    } else {
                        System.out.print(brown + Plateau[ligne][colonne] + "  " + RESET);
                    }
                }

            }

            System.out.println();

        }

    }

//pour faire la couleur des pions on a mis les chiffres

    // sert a placer les pions noir noté 1 au début
    public static void pionsdebut(int Plateau[][]) {
        for (int ligne = 0; ligne < 4; ligne++) {
            for (int colonne = 0; colonne < Plateau[ligne].length; colonne++) {
                if (ligne % 2 == 0) {
                    if (colonne % 2 == 0) {
                        Plateau[ligne][colonne] = 1;
                    }

                } else {
                    if (colonne % 2 != 0) {
                        Plateau[ligne][colonne] = 1;
                    }
                }

            }

        }
// sert a placer les pions blanc noté 2 au début
        for (int ligne = 6; ligne < 10; ligne++) {
            for (int colonne = 0; colonne < Plateau[ligne].length; colonne++) {
                if (ligne % 2 == 0) {
                    if (colonne % 2 == 0) {
                        Plateau[ligne][colonne] = 2;
                    }

                } else {
                    if (colonne % 2 != 0) {
                        Plateau[ligne][colonne] = 2;
                    }
                }

            }

        }
    }
    public static void changertour(int Plateau[][], int tour ){
        System.out.println("C'est le tour des blancs ");
        tour = 1;
        while (tour == 1) {

        }
    }
    public static void verifierSiNegatif(int jouer){ // verifie si le chiffre est negatif ou superieur a 10 
        Scanner sc = new Scanner(System.in);

        while (jouer < 0 || jouer > 10 ) {
            System.out.println("retaper");
            jouer = sc.nextInt();
        }
        
    }

    public static void bougepion(int Plateau[][], int tour ){
        Scanner sc = new Scanner(System.in);
        int pionligne, pioncolonne, colonejouer, lignejouer;

        System.out.println("entrer le pion que vous jouer : ");

        System.out.println("premier chiffre = ligne");
        pionligne = sc.nextInt();
        verifierSiNegatif(pionligne);

        System.out.println("deuxieme chiffre = colonne");
        pioncolonne =  sc.nextInt();
        verifierSiNegatif(pioncolonne);

        if (Plateau[pionligne][pioncolonne] == 1 || Plateau[pionligne][pioncolonne] == 2) {
            
        }

        

        if (tour == 1) {
            int pion = Plateau[pionligne][pioncolonne];
            System.out.println(pion);
            while (pion != 1) {
                System.out.println("Réessayer, Tour aux noirs");

                System.out.println("premier chiffre = ligne");
                pionligne = sc.nextInt();
                verifierSiNegatif(pionligne);

                System.out.println("deuxieme chiffre = colonne");
                pioncolonne = sc.nextInt();
                verifierSiNegatif(pioncolonne);
                pion = Plateau[pionligne][pioncolonne];
            }


            System.out.println("entrer oû vous voulez jouer");

            System.out.println("premier chiffre = ligne");
            lignejouer = sc.nextInt();
            verifierSiNegatif(lignejouer);

            System.out.println("deuxieme chiffre = colonne");
            colonejouer = sc.nextInt();
            verifierSiNegatif(colonejouer);

            while  ( Plateau[pionligne][pioncolonne] == 1) {
                System.out.println("Erreur, vous ne pouvez pas jouer sur un pion de votre couleur");
                System.out.println("entrer oû vous voulez jouer");

                System.out.println("premier chiffre = ligne");
                lignejouer = sc.nextInt();
                verifierSiNegatif(lignejouer);

                System.out.println("deuxieme chiffre = colonne");
                colonejouer = sc.nextInt();
                verifierSiNegatif(colonejouer);


            }
            bougerPionNoir(Plateau, pionligne, pioncolonne, lignejouer, colonejouer);
            tour = 2;
            
        }
        else if (tour == 2) {
            int pion = Plateau[pionligne][pioncolonne];
            System.out.println(pion);
            while (pion != 2) {
                System.out.println("Réessayer, Tour aux blancs");

                System.out.println("premier chiffre = ligne");
                pionligne = sc.nextInt();
                verifierSiNegatif(pionligne);

                System.out.println("deuxieme chiffre = colonne");
                pioncolonne = sc.nextInt();
                verifierSiNegatif(pioncolonne);
                pion = Plateau[pionligne][pioncolonne];
            }


            System.out.println("entrer oû vous voulez jouer");

            System.out.println("premier chiffre = ligne");
            lignejouer = sc.nextInt();
            verifierSiNegatif(lignejouer);

            System.out.println("deuxieme chiffre = colonne");
            colonejouer = sc.nextInt();
            verifierSiNegatif(colonejouer);

             while  ( Plateau[pionligne][pioncolonne] == 2) {
                System.out.println("Erreur, vous ne pouvez pas jouer sur un pion de votre couleur");
                System.out.println("entrer oû vous voulez jouer");

                System.out.println("premier chiffre = ligne");
                lignejouer = sc.nextInt();
                verifierSiNegatif(lignejouer);

                System.out.println("deuxieme chiffre = colonne");
                colonejouer = sc.nextInt();
                verifierSiNegatif(colonejouer);


            }
            bougerPionblanc(Plateau, pionligne, pioncolonne, lignejouer, colonejouer); 
            tour = 1;

        }
        
    

    }
    public static void bougerPionNoir(int Plateau[][], int pionlignejouer, int pioncolonnejouer, int lignejouer, int colonejouer) {

        if(lignejouer == 9 && colonejouer == 9){ // verifie si il est en 9 9 si 9 9 alors il verifie que si il y a un 1 sur le 8 8 pour pas que le
            if(Plateau[lignejouer-1][colonejouer-1] == 1){
                Plateau[lignejouer][colonejouer] = 1 ;
                Plateau[pionlignejouer][pioncolonnejouer] = 0 ;
            }
            else {
                System.out.println("ERREUR");
                bougepion(Plateau, 1 );
            }
        }
        else if(lignejouer == 0 && colonejouer == 0){
            if(Plateau[pionlignejouer+1][pioncolonnejouer+1] == 1){
                Plateau[lignejouer][colonejouer] = 1 ;
                Plateau[pionlignejouer][pioncolonnejouer] = 0 ;
            }
            else {
                System.out.println("ERREUR");
                bougepion(Plateau, 1 );
            }
        }
        else if (lignejouer == 0) {
            if(Plateau[pionlignejouer+1][pioncolonnejouer+1] == 1 || Plateau[pionlignejouer+1][pioncolonnejouer-1] == 1){
                Plateau[lignejouer][colonejouer] = 1 ;
                Plateau[pionlignejouer][pioncolonnejouer] = 0 ;
            }
            else {
                System.out.println("ERREUR");
                bougepion(Plateau, 1 );
            }
        }
        else if (Plateau[lignejouer-1][colonejouer-1] == 1 ||Plateau[lignejouer-1][colonejouer+1] == 1 ){
            if ((colonejouer+1 == pioncolonnejouer || colonejouer - 1 == pioncolonnejouer) && pionlignejouer == lignejouer-1  ){
                Plateau[lignejouer][colonejouer] = 1 ;
                Plateau[pionlignejouer][pioncolonnejouer] = 0 ;
            }
            else {
                System.out.println("ERREUR");
                bougepion(Plateau, 1 );
            }



        }
        else {
            System.out.println("ERREUR");
        }
    }

    public static void bougerPionblanc(int Plateau[][], int pionlignejouer, int pioncolonnejouer, int lignejouer, int colonejouer) {

        if(lignejouer == 9 && colonejouer == 9){ // verifie si il est en 9 9 si 9 9 alors il verifie que si il y a un 1 sur le 8 8 pour pas que le
            if(Plateau[lignejouer-1][colonejouer-1] == 2){
                Plateau[lignejouer][colonejouer] = 2 ;
                Plateau[pionlignejouer][pioncolonnejouer] = 0 ;
            }
            else {
                System.out.println("ERREUR 5 ");
                bougepion(Plateau, 2 );
            }
        }
        else if(lignejouer == 0 && colonejouer == 0){
            if(Plateau[pionlignejouer+1][pioncolonnejouer+1] == 2){
                Plateau[lignejouer][colonejouer] = 2 ;
                Plateau[pionlignejouer][pioncolonnejouer] = 0 ;
            }
            else {
                System.out.println("ERREUR 4 ");
                bougepion(Plateau, 2 );
            }
        }
        else if (lignejouer == 0) {
            if(Plateau[pionlignejouer+1][pioncolonnejouer+1] == 2 || Plateau[pionlignejouer+1][pioncolonnejouer-1] == 2){
                Plateau[lignejouer][colonejouer] = 2 ;
                Plateau[pionlignejouer][pioncolonnejouer] = 0 ;
            }
            else {
                System.out.println("ERREUR 3 ");
                bougepion(Plateau, 2 );
            }
        }
        else if (Plateau[lignejouer+1][colonejouer-1] == 2 ||Plateau[lignejouer+1][colonejouer+1] == 2 ){
             if ((colonejouer + 1 == pioncolonnejouer || colonejouer - 1 == pioncolonnejouer) && pionlignejouer == lignejouer + 1){
                Plateau[lignejouer][colonejouer] = 2 ;
                Plateau[pionlignejouer][pioncolonnejouer] = 0 ;
            }
            else {
                System.out.println("ERREUR 1 ");
                bougepion(Plateau, 2 );
            }



        }
        else{
            System.out.println("ERREUR 2 ");
            bougepion(Plateau, 2 );

        }

    }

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