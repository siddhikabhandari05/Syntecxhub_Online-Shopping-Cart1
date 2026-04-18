import java.util.*;

public class ShoppingCart {
    ArrayList<Product> products = new ArrayList<>();
    HashMap<String, Integer> cart = new HashMap<>();
    void addProduct(Product p){
        products.add(p);
    }

    void showProducts(){
        System.out.println("\n---Products---");
        for(Product p : products){
            System.out.println(p.id + " . " + p.name + "- Rs." + p.price);
        }
    }

    void addToCart(int id, int qty){
        for(Product p : products){
            if(p.id ==id){
                cart.put(p.name, qty);
                System.out.println(p.name + " added!");
                return;
            }
        }
        System.out.println("Product not found");
    }

    void viewCart(){
        if(cart.isEmpty()){
            System.out.println("Cart is Empty");
            return;
        }
        System.out.println("\n---Your Cart---");
        for(String name : cart.keySet()){
            System.out.println(name + " x " + cart.get(name));
        }
    }

    void getTotal(){
        double total = 0;
        for(Product p : products){
            if(cart.containsKey(p.name)){
                total += p.price * cart.get(p.name);
            }
        }
        System.out.println("Total = Rs." + total);
    }

    void checkout() {
        getTotal();
        cart.clear();
        System.out.println("Order Placed!");
    }
}
