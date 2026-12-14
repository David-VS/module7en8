package be.ehb.demo.easy;

public class NonFictie extends Boek{

    public String photoURL;

    public NonFictie(int ISBN, String titel) {
        super(ISBN, titel);
    }

    public String getPhotoURL() {
        return photoURL;
    }

    public void setPhotoURL(String photoURL) {
        this.photoURL = photoURL;
    }
}
