package Lab3;

import java.util.ArrayList;

public class Store {

    private ArrayList<User> user = new ArrayList<User>();
    private ArrayList<Media> media = new ArrayList<Media>();

    public Store() {
        this.user = new ArrayList<>();
        this.media = new ArrayList<>();
    }

    public Store(ArrayList<User> user, ArrayList<Media> media) {
        this.user = user;
        this.media = media;
    }

    public ArrayList<User> getUser() {
        return user;
    }

    public void setUser(ArrayList<User> user) {
        this.user = user;
    }

    public ArrayList<Media> getMedia() {
        return media;
    }

    public void setMedia(ArrayList<Media> media) {
        this.media = media;
    }

    public void addUser(User user) {
        this.user.add(user);
    }

    public ArrayList<User> displayUsers() {
        System.out.println("List of users:");
        for (User u : user) {
            System.out.println(u);
        }
        return user;
    }

    public void addMedia(Media media) {
        this.media.add(media);
    }

    public ArrayList<Media> displayMedia() {
        System.out.println("List of media:");
        for (Media m : media) {
            System.out.println(m);
        }
        return media;
    }

    public Book searchBook(String title) {
        for (Media m : media) {
            if (m instanceof Book && m.getTitle() != null && m.getTitle().equalsIgnoreCase(title)) {
                return (Book) m;
            }
        }
        return null;
    }
}
