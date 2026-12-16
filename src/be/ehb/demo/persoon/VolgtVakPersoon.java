package be.ehb.demo.persoon;

public class VolgtVakPersoon {

    private Persoon p ;

    public VolgtVakPersoon(Persoon p) {
        this.p = p;
    }

    public void volgtVak(String vaknaam){
        System.out.println(p.getVoornaam() + " volgt nu " + vaknaam);
    }
}
