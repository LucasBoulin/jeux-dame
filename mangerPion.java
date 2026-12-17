
public class mangerPion {

    public static boolean  verifierPionBlancACoter(int Plateau[][], int tour ,int pionlignejouer, int pioncolonnejouer, int lignejouer, int colonejouer) {

      if(Plateau[pionlignejouer + 1][pioncolonnejouer + 1] == 2 ||
         Plateau[pionlignejouer + 1][pioncolonnejouer - 1] == 2 ||
         Plateau[pionlignejouer - 1][pioncolonnejouer + 1] == 2 ||
         Plateau[pionlignejouer - 1][pioncolonnejouer - 1] == 2 )
        {
        return true;
      }

      return false;
  }

    public static boolean  verifierPionNoirACoter(int Plateau[][], int tour ,int pionlignejouer, int pioncolonnejouer, int lignejouer, int colonejouer) {

      if(Plateau[pionlignejouer + 1][pioncolonnejouer + 1] == 1 ||
         Plateau[pionlignejouer + 1][pioncolonnejouer - 1] == 1 ||
         Plateau[pionlignejouer - 1][pioncolonnejouer + 1] == 1 ||
         Plateau[pionlignejouer - 1][pioncolonnejouer - 1] == 1 )
        {
        return true;
      }

      return false;
  }

}
