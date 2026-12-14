package be.ehb.demo;

import be.ehb.demo.persoon.Persoon;
import be.ehb.demo.persoon.PersoonFormulier;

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

        Persoon gebruiker = PersoonFormulier.persoonBuilder();

        System.out.println(gebruiker);

        System.out.println("programma is afgesloten");
    }
}
