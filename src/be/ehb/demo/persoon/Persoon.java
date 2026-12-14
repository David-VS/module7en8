package be.ehb.demo.persoon;

import java.time.LocalDate;

public class Persoon {

    private String voornaam, achternaam;
    private LocalDate geboortedatum;

    public Persoon() {
    }

    protected String getVoornaam() {
        return voornaam;
    }

    protected void setVoornaam(String voornaam) {
        this.voornaam = voornaam;
    }

    protected String getAchternaam() {
        return achternaam;
    }

    protected void setAchternaam(String achternaam) {
        this.achternaam = achternaam;
    }

    protected LocalDate getGeboortedatum() {
        return geboortedatum;
    }

    protected void setGeboortedatum(LocalDate geboortedatum) {
        this.geboortedatum = geboortedatum;
    }

    @Override
    public String toString() {
        return "Persoon{" +
                "voornaam='" + voornaam + '\'' +
                ", achternaam='" + achternaam + '\'' +
                ", geboortedatum=" + geboortedatum +
                '}';
    }
}
