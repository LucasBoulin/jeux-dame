
public class Main {
  

    public static void main(String[] args) {
        int Plateau[][];
        int tour = 1 ;
        Plateau = new int[10][10];
        
        System.out.println("------------------------------");
        System.out.println("Le jeu de dames français ");
        System.out.println("si 1 = pions bleu  et si 11 = dame noir ");
        System.out.println("si 2 = pions blanc et si 22 = dame blanc ");
        System.out.println("------------------------------");
        reglejeuProgramme.reglejeu();
        System.out.println("------------------------------");
        
        pionsdebutProgramme.pionsdebut(Plateau);
        afficherPlateauProgramme.affichagePlateau(Plateau);
        
        while (gagnerProgramme.gagner(Plateau) == 0) {
            bougepionProgramme.bougepion(Plateau, tour);
            afficherPlateauProgramme.affichagePlateau(Plateau);

            // On alterne le tour entre 1 (noirs) et 2 (blancs)
            if (tour == 1) {
                tour = 2;
            } else {
                tour = 1;
            }
        }

       
        switch (gagnerProgramme.gagner(Plateau)) {
            case 1:
                System.out.println("Les noirs ont gagné !");
                break;
            case 2:
                System.out.println("Les blancs ont gagné !");
                break;
        }


  }
}