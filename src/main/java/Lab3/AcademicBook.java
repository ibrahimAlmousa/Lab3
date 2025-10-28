package Lab3;

public class AcademicBook extends Book {

    private String subject;

    public AcademicBook() {
        super();
    }

    public AcademicBook(String title, String auteur, String ISBN, double price, int stock, String subject) {
        super(title, auteur, ISBN, price, stock);
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    @Override
    public String getMediaType() {
        if (getAverge() >= 4.5) {
            return "Bestselling AcademicBook";
        } else {
            return "AcademicBook";
        }
    }

    @Override
    public String toString() {
        return getMediaType() + " - Title: " + getTitle()
                + ", Author: " + getAuteur()
                + ", Subject: " + subject
                + ", Price: " + getPrice() + " SAR";
    }
}
