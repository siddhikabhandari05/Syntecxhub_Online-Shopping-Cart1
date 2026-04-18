import java.util.*;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        ShoppingCart shop = new ShoppingCart();

        shop.addProduct(new Product(1, "Laptop", 52000));
        shop.addProduct(new Product(2, "Mouse", 500));
        shop.addProduct(new Product(3, "Keyboard", 1200));
        shop.addProduct(new Product(4, "Headphones", 2000));
        shop.addProduct(new Product(5, "USB Cable", 150));

        int choice;
        do{
            System.out.println("\n1. Show Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Total");
            System.out.println("5. Checkout");
            System.out.println("0. Exit");
            System.out.println("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: shop.showProducts(); break;
                case 2:
                    System.out.println("Products ID: ");
                    int id = sc.nextInt();
                    System.out.println("Quantity: ");
                    int qty = sc.nextInt();
                    shop.addToCart(id, qty);
                    break;
                case 3: shop.viewCart(); break;
                case 4: shop.getTotal(); break;
                case 5: shop.checkout(); break;
                case 0: System.out.println("Exit");
                default: System.out.println("Wrong Choice!!");

            }
        } while (choice != 0);
    }
}
