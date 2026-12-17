import java.util.Scanner;

public class verifierSiNegatifProgramme {
    
     public static void verifierSiNegatif(int jouer){ // verifie si le chiffre est negatif ou superieur a 10 
        Scanner sc = new Scanner(System.in);

        while (jouer < 0 || jouer > 10 ) {
            System.out.println("retaper");
            jouer = sc.nextInt();
        }
        
    }

}
