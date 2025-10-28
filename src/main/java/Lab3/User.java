package Lab3;

import java.util.ArrayList;

public class User {

    private String userName;
    private String email;
    private ArrayList<Media> purchaseMediaList = new ArrayList<>();
    private ArrayList<Media> shoppingCart = new ArrayList<>();

    public User() {
        this.purchaseMediaList = new ArrayList<>();
        this.shoppingCart = new ArrayList<>();
    }

    public User(String userName, String email) {
        this.userName = userName;
        this.email = email;
        this.purchaseMediaList = new ArrayList<>();
        this.shoppingCart = new ArrayList<>();
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public ArrayList<Media> getPurchaseMediaList() {
        return purchaseMediaList;
    }

    public void setPurchaseMediaList(ArrayList<Media> purchaseMediaList) {
        this.purchaseMediaList = purchaseMediaList;
    }

    public ArrayList<Media> getShoppingCart() {
        return shoppingCart;
    }

    public void setShoppingCart(ArrayList<Media> shoppingCart) {
        this.shoppingCart = shoppingCart;
    }

    public boolean addToCart(Media media) {
        if (media == null) return false;
        return shoppingCart.add(media);
    }

    public boolean removeFromCart(Media media) {
        if (media == null) return false;
        return shoppingCart.remove(media);
    }

    public void checkOut() {
        if (shoppingCart.isEmpty()) {
            System.out.println("cart is empty.");
            return;
        }
        purchaseMediaList.addAll(shoppingCart);
        shoppingCart.clear();
        System.out.println("completed checkout");
    }
}
