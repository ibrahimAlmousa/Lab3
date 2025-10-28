package Lab3;

public class Main {
    public static void main(String[] args) {

        Store store = new Store();

        User u1 = new User("Ibrahim", "ibrahim@example.com");
        User u2 = new User("Mona", "mona@example.com");
        store.addUser(u1);
        store.addUser(u2);

        Book b1 = new Book("Clean Code", "Robert C. Martin", "9780132350884", 45.0, 5);
        Novel n1 = new Novel("The Alchemist", "Paulo Coelho", "9780061122415", 30.0, 3, "Fiction");
        AcademicBook a1 = new AcademicBook("Introduction to Algorithms", "Cormen", "9780262033848", 120.0, 2, "Algorithms");
        Movie mv1 = new Movie("Inception", "Christopher Nolan", "MOV001", 20.0, 148);
        Movie mv2 = new Movie("Memento", "Christopher Nolan", "MOV002", 15.0, 113);
        Music mu1 = new Music("Blinding Lights", "The Weeknd", "MUS001", 9.5, "The Weeknd");
        Music mu2 = new Music("Starboy", "The Weeknd", "MUS002", 12.0, "The Weeknd");

        store.addMedia(b1);
        store.addMedia(n1);
        store.addMedia(a1);
        store.addMedia(mv1);
        store.addMedia(mv2);
        store.addMedia(mu1);
        store.addMedia(mu2);

        store.displayUsers();
        store.displayMedia();

        b1.purchase(u1);
        n1.purchase(u1);
        u1.addToCart(mv1);
        u1.removeFromCart(mv1);
        u1.addToCart(mv2);
        u1.checkOut();

        mu2.listen(u1);

        Review r1 = new Review("Ibrahim", 5, "Great book!");
        Review r2 = new Review("Ali", 4, "Very useful.");
        b1.addReview(r1);
        b1.addReview(r2);
        System.out.println("Average rating for \"" + b1.getTitle() + "\": " + b1.getAverge());
        System.out.println("Type: " + b1.getMediaType());
        System.out.println("Type (Novel): " + n1.getMediaType());
        System.out.println("Type (AcademicBook): " + a1.getMediaType());

        System.out.println("Recommend similar movies to " + mv1.getTitle() + ": " + mv1.recommendSimilarMovies(store.getMedia()
                .stream()
                .filter(m -> m instanceof Movie)
                .map(m -> (Movie) m)
                .collect(java.util.stream.Collectors.toCollection(java.util.ArrayList::new))).size() + " found");

        System.out.println(mu1.toString());
        System.out.println(mv2.toString());
        System.out.println(a1.toString());
    }
}
