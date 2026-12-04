public class This
{

    // Instance variables
    private String name;
    private int age;

    // 1. Using 'this' to resolve naming conflict between
    //    constructor parameters and instance variables
    public This(String name, int age) {
        this.name = name;   // this.name = instance variable, name = parameter
        this.age = age;
    }

    // 2. Using 'this()' to call another constructor of the same class
    //    (constructor chaining). It must be the first statement.
    public This(String name) {
        this(name, 18);     // calls the two-parameter constructor with default age
    }

    // 3. Using 'this' to call another method of the current object
    public void display() {
        this.printDetails();    // same as calling printDetails() directly
    }

    private void printDetails() {
        System.out.println("Name: " + this.name + ", Age: " + this.age);
    }

    // 4. Returning the current object using 'this' (method chaining)
    public This setName(String name) {
        this.name = name;
        return this;        // returns the current object
    }

    public This setAge(int age) {
        this.age = age;
        return this;
    }

    // 5. Passing the current object as an argument to another method
    public void register() {
        Registry.add(this); // 'this' refers to the current object
    }

    public String getName() {
        return name;
    }

    public static void main(String[] args) {
        // Using the constructor with both parameters
        This p1 = new This("Amit", 25);
        p1.display();               // Name: Amit, Age: 25

        // Using constructor chaining (age defaults to 18)
        This p2 = new This("Sneha");
        p2.display();               // Name: Sneha, Age: 18

        // Using method chaining, which works because setters return 'this'
        p2.setName("Priya").setAge(30).display();   // Name: Priya, Age: 30

        // Passing 'this' to another class's method
        p1.register();              // Registered: Amit
    }
}

// Helper class used to show 'this' being passed as an argument
class Registry {
    static void add(This obj) {
        System.out.println("Registered: " + obj.getName());
    }
}