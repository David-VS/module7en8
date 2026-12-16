package be.ehb.demo;

import be.ehb.demo.data.UserSettings;
import be.ehb.demo.persoon.Persoon;
import be.ehb.demo.persoon.PersoonFormulier;
import be.ehb.demo.persoon.PersoonInvoerException;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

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

        /*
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
        */

        File padNaarBestand = new File("bestanden\\notes.txt");
        try(FileInputStream fis = new FileInputStream(padNaarBestand)){
            String tekstUitbestand = "";
            int lezen;
            while( (lezen = fis.read()) != -1 ){
                tekstUitbestand += (char)lezen;
            }
            System.out.println(tekstUitbestand);
        }catch(IOException fout){
            System.out.println("ongeldig bestand");
        }


        File padNaarUitgaven = new File("bestanden\\uitgaven.txt");

        try(DataInputStream bis = new DataInputStream(
                                    new BufferedInputStream(
                                    new FileInputStream(padNaarUitgaven)))
        ){
            String regel;
            while((regel = bis.readLine()) != null){
                System.out.println(regel);
            }


        }catch(IOException fout){
            System.out.println("fout met invoer getallen");
        }



        try(DataOutputStream dos = new DataOutputStream(
                        new BufferedOutputStream(
                        new FileOutputStream("bestanden\\net_aangemaakt.txt")
                ))){

            dos.writeUTF("test of ik iets kan opslaan");
            dos.writeDouble(45);
            dos.writeUTF("nog iets");

        }catch(IOException fout){

        }



        File userSettingsPad = new File("bestanden\\usersettings.data");

        try(ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(userSettingsPad)
        )){

            UserSettings toSave = new UserSettings("jefke", true);
            oos.writeObject(toSave);

        }catch(IOException fout){

        }



        try(ObjectInputStream ois = new ObjectInputStream(
                                new FileInputStream(userSettingsPad)
        )){

            UserSettings us = (UserSettings) ois.readObject();
            System.out.println(us);

        }catch(IOException fout){
            //fout om bestand te vinden/openen
        }catch(ClassNotFoundException fout){
            //data die we inladen komt niet overeen met onze java class
        }

    }
}
