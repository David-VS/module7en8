package be.ehb.demo.data;

import java.io.Serializable;

public class UserSettings implements Serializable {

    private String displayname;
    private boolean darkmode;

    public UserSettings(String displayname, boolean darkmode) {
        this.displayname = displayname;
        this.darkmode = darkmode;
    }

    public String getDisplayname() {
        return displayname;
    }

    public void setDisplayname(String displayname) {
        this.displayname = displayname;
    }

    public boolean isDarkmode() {
        return darkmode;
    }

    public void setDarkmode(boolean darkmode) {
        this.darkmode = darkmode;
    }

    @Override
    public String toString() {
        return "UserSettings{" +
                "displayname='" + displayname + '\'' +
                ", darkmode=" + darkmode +
                '}';
    }
}
