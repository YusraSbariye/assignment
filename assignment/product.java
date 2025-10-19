package assignment;

public class  product{

    public static void main(String[] args) {
        product p1 =
                new product("P101", "watch", 100, 20);
        product p2 =
                new product("P102", "bag", 90, 10);
        System.out.println("Product: " + p1.getName());
        System.out.println("Original Price: $" + p1.getPrice());
        System.out.println("Price After " + p1.getDiscount() + "% Discount: $" + p1.priceAfterDiscount());
        System.out.println("Final Price (with 7% VAT): $" + p1.finalPrice());
        System.out.println();
        System.out.println("Product: " + p2.getName());
        System.out.println("Original Price: $" + p2.getPrice());
        System.out.println("Price After " + p2.getDiscount() + "% Discount: $" + p2.priceAfterDiscount());
        System.out.println("Final Price (with 7% VAT): $" + p2.finalPrice());
    }

    private String id;
        private String name;
        private double price;
        private double discount;


        public product(String id, String name, double price, double discount) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.discount = discount;
        }
        public String getId() { return id; }
        public String getName() { return name; }
        public double getPrice() { return price; }
        public double getDiscount() { return discount; }

        public double priceAfterDiscount() {
            return price - (price * discount / 100);
        }
        public double finalPrice() {
            double discountedPrice = priceAfterDiscount();
            return discountedPrice + (discountedPrice * 0.07);
        }

}
