class LibraryBook {

    String title;
    double price;

    // default constructor
    LibraryBook() {
        title = "Unknown";
        price = 0;
    }

    // parameterized constructor
    LibraryBook(String t) {
        title = t;
        price = 500;
    }

    // parameterized constructor
    LibraryBook(String t, double p) {
        title = t;
        price = p;
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {

        LibraryBook b1 = new LibraryBook();
        LibraryBook b2 = new LibraryBook("Java Basics");
        LibraryBook b3 = new LibraryBook("OOP in Java", 850);

        b1.display();
        b2.display();
        b3.display();
    }
}
