
public class mangerPion {

    public static boolean  verifierPionACote(int Plateau[][], int tour, int ligneDepart, int colonneDepart) {
      if(tour == 1) {
      if(Plateau[ligneDepart + 1][colonneDepart + 1] == 2 ||
         Plateau[ligneDepart + 1][colonneDepart - 1] == 2 ||
         Plateau[ligneDepart - 1][colonneDepart + 1] == 2 ||
         Plateau[ligneDepart - 1][colonneDepart - 1] == 2 )
        {
        return true;
        }
      }
    else {
      if(Plateau[ligneDepart + 1][colonneDepart + 1] == 1 ||
         Plateau[ligneDepart + 1][colonneDepart - 1] == 1 ||
         Plateau[ligneDepart - 1][colonneDepart + 1] == 1 ||
         Plateau[ligneDepart - 1][colonneDepart - 1] == 1 )
        {
        return true;
        }
      }
    return false;
  }
  public static void mangerLePion(int Plateau[][],int tour, int ligneDepart, int colonneDepart) {
    if (mangerPion.verifierPionACote(Plateau, tour, ligneDepart, colonneDepart)) {
      int[][] Plateau[ligneDepart + 1][colonneDepart + 1];
      switch(diag) {
        case 1: 
      }
    }
  }

