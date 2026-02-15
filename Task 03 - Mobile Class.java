class Mobile {

    String brand;
    String model;
    double price;

    // default constructor
    Mobile() {
        this("Unknown", "Default", 0);
    }

    // parameterized constructor
    Mobile(String b) {
        this(b, "Default", 0);
    }

    // parameterized constructor
    Mobile(String b, String m) {
        this(b, m, 0);
    }

    // Main constructor - actualy working done here
    Mobile(String b, String m, double p) {
        brand = b;
        model = m;
        price = p;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {

        Mobile m1 = new Mobile();
        Mobile m2 = new Mobile("Samsung");
        Mobile m3 = new Mobile("Apple", "iPhone 17 Pro Max");
        Mobile m4 = new Mobile("Google", "Pixel 10 Pro", 180000);

        m1.display();
        m2.display();
        m3.display();
        m4.display();
    }
}
