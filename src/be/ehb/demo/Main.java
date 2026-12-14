package be.ehb.demo;

import be.ehb.demo.persoon.Persoon;
import be.ehb.demo.persoon.PersoonFormulier;
import be.ehb.demo.persoon.PersoonInvoerException;

import java.util.ArrayList;

public class Main {

    static void main(String[] args) {

        //als er een fout is, stopt de uitvoer niet
        try {
            ArrayList<String> namenLijst = null;
            namenLijst.add("Yusef");
        }catch(NullPointerException fout){
            System.out.println(fout.getLocalizedMessage());
            System.out.println("probeer opnieuw uit te voeren");
        }

        Persoon gebruiker = null;
        while(gebruiker == null) {
            try {
                gebruiker = PersoonFormulier.persoonBuilder();
            } catch (PersoonInvoerException fout) {
                System.out.println("verkeerde invoer " + fout.getMessage());
            } finally {
                //of het lukte of niet, wat wil je sowieso nog uitvoeren
                //typisch cleanup
            }
        }

        System.out.println("programma is afgesloten");
    }
}
