package Lab3;

import java.util.ArrayList;

public class Movie extends Media {

    private int duration;

    public Movie() {
        super();
    }

    public Movie(String title, String auteur, String ISBN, double price, int duration) {
        super(title, auteur, ISBN, price);
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void watch(User user) {
        user.checkOut();
    }

    public ArrayList<Movie> recommendSimilarMovies(ArrayList<Movie> movieCatalog) {
        ArrayList<Movie> similar = new ArrayList<>();
        for (Movie m : movieCatalog) {
            if (m.getAuteur().equalsIgnoreCase(getAuteur())) {
                similar.add(m);
            }
        }
        return similar;
    }

    public String getMediaType() {
        if (duration >= 120) {
            return "Long Movie";
        } else {
            return "Movie";
        }
    }

    public String toString() {
        return getMediaType() + " - Title: " + getTitle()
                + ", Director: " + getAuteur()
                + ", Duration: " + duration + " min"
                + ", Price: " + getPrice() + " SAR";
    }
}
