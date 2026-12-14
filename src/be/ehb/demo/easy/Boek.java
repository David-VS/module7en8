package be.ehb.demo.easy;

import java.util.Objects;

public class Boek {

    private final int ISBN;
    private String titel;

    public Boek(int ISBN, String titel) {
        this.ISBN = ISBN;
        this.titel = titel;
    }

    public int getISBN() {
        return ISBN;
    }

    public String getTitel() {
        return titel;
    }

    public void setTitel(String titel) {
        this.titel = titel;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Boek boek = (Boek) o;
        return ISBN == boek.ISBN && Objects.equals(titel, boek.titel);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ISBN, titel);
    }
}
