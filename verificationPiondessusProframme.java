public class verificationPiondessusProframme {
    public static boolean verificationPiondessu(int Plateau[][], int lignejouer, int colonejouer , int couleur) {
        if (Plateau[lignejouer][colonejouer] == couleur) {
            return true;
        }
        return false; 
    }
}
