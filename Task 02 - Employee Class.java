class Employee {

    int id;
    String name;
    double salary;

    // parameterized constructor
    Employee(int i, String n, double s) {
        id = i;
        name = n;
        salary = s;
    }

    // Copy constructor
    Employee(Employee e) {
        id = e.id;
        name = e.name;
        salary = e.salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);    }

    public static void main(String[] args) {

        Employee original = new Employee(101, "Ali", 50000);

        // making temporary object
        Employee duplicate = new Employee(original);

        // changing temporary object to transfer
        duplicate.name = "Ahmed";
        duplicate.salary = 70000;

        System.out.println("Original Object:");
        original.display();

        System.out.println("Duplicate Object:");
        duplicate.display();
    }
}
