package be.ehb.demo.persoon;

import java.time.LocalDate;
import java.util.Scanner;

public class PersoonFormulier {

    public static Persoon persoonBuilder() throws PersoonInvoerException{

        Scanner tekstInvoer = new Scanner(System.in);

        System.out.println("Geef een voornaam");
        String voornaam = tekstInvoer.nextLine();

        System.out.println("Geef een achternaam");
        String achternaam = tekstInvoer.nextLine();

        System.out.println("Geef een geboortedatum YYYY-MM-DD");
        String datumAlsString = tekstInvoer.nextLine();
        LocalDate geboortedatum = LocalDate.parse(datumAlsString);

        Persoon newPersoon = new Persoon();
        if(voornaam.length() >= 2) {
            newPersoon.setVoornaam(voornaam);
        }else {
            throw new PersoonInvoerException("Voornaam niet lang genoeg");
        }
        newPersoon.setAchternaam(achternaam);
        newPersoon.setGeboortedatum(geboortedatum);

        return newPersoon;
    }

}
