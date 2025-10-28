package Lab3;

import java.util.ArrayList;
import java.util.List;

public class Music extends Media {

    private String artist;

    public Music() {
        super();
    }

    public Music(String title, String auteur, String ISBN, double price, String artist) {
        super(title, auteur, ISBN, price);
        this.artist = artist;
    }

    public void listen(User user) {
        user.getPurchaseMediaList().add(this);
        System.out.println(user.getUserName() + " is listening to: " + getTitle());
    }

    public List<Music> generatePlaylist(List<Music> musicCatalog) {
        List<Music> similarSongs = new ArrayList<>();
        for (Music m : musicCatalog) {
            if (!m.getTitle().equalsIgnoreCase(getTitle())
                    && m.getAuteur().equalsIgnoreCase(getAuteur())) {
                similarSongs.add(m);
            }
        }
        return similarSongs;
    }

    @Override
    public String getMediaType() {
        if (getPrice() >= 10) {
            return "Premium Music";
        } else {
            return "Music";
        }
    }

    @Override
    public String toString() {
        return getMediaType() + " - Title: " + getTitle()
                + ", Artist: " + artist
                + ", Price: " + getPrice() + " SAR";
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }
}
