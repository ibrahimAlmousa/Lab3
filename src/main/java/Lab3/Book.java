package Lab3;

import java.util.ArrayList;

public class Book extends Media {

    private int stock;
    private ArrayList<Review> review;

    public Book() {
        super();
        this.review = new ArrayList<>();
    }

    public Book(String title, String auteur, String ISBN, double price, int stock) {
        super(title, auteur, ISBN, price);
        this.stock = stock;
        this.review = new ArrayList<>();
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public ArrayList<Review> getReview() {
        return review;
    }

    public void setReview(ArrayList<Review> review) {
        this.review = review;
    }

    public void addReview(Review r) {
        review.add(r);
    }

    public double getAverge() {
        if (review.isEmpty()) return 0;
        double sum = 0;
        for (Review r : review) {
            sum += r.getRating();
        }
        return sum / review.size();
    }

    public void purchase(User user) {
        if (stock > 0) {
            user.addToCart(this);
            stock--;
            System.out.println("Book added to " + user.getUserName() + "'s cart.");
        } else {
            System.out.println("Out of stock for: " + getTitle());
        }
    }

    public boolean isBestSeller() {
        return getAverge() > 4.5;
    }

    public void restock(int quantity) {
        if (quantity > 0) {
            stock += quantity;
            System.out.println("Restocked " + quantity + " copies of " + getTitle());
        }
    }

    @Override
    public String getMediaType() {
        if (isBestSeller()) {
            return "Bestselling Book";
        } else {
            return "Book";
        }
    }

    @Override
    public String toString() {
        return getMediaType() + " - Title: " + getTitle()
                + ", Author: " + getAuteur()
                + ", Stock: " + stock
                + ", Price: " + getPrice() + " SAR";
    }
}
