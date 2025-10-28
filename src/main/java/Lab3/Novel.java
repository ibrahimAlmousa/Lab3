package Lab3;

public class Novel extends Book {

    private String genre;

    public Novel() {
        super();
    }

    public Novel(String title, String auteur, String ISBN, double price, int stock, String genre) {
        super(title, auteur, ISBN, price, stock);
        this.genre = genre;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    @Override
    public String getMediaType() {
        if (getAverge() >= 4.5) {
            return "Bestselling Novel";
        } else {
            return "Novel";
        }
    }

    @Override
    public String toString() {
        return getMediaType() + " - Title: " + getTitle()
                + ", Author: " + getAuteur()
                + ", Genre: " + genre
                + ", Price: " + getPrice() + " SAR";
    }
}
