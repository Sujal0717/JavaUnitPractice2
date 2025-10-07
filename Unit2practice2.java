import java.util.*;  // Import for List and Collections

// Employee class with name, age, and salary fields
class Employee {
    private String name;
    private int age;
    private double salary;

    // Constructor
    public Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    // Getters
    public String getName() { return name; }
    public int getAge() { return age; }
    public double getSalary() { return salary; }

    // To display employee details
    @Override
    public String toString() {
        return String.format("Name: %-10s | Age: %-3d | Salary: %.2f", name, age, salary);
    }
}

public class SortEmployees {
    public static void main(String[] args) {

        // Create a list of Employee objects
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Ashish", 25, 50000));
        employees.add(new Employee("Smaran", 30, 65000));
        employees.add(new Employee("Vaibhav", 22, 40000));
        employees.add(new Employee("Ritika", 28, 70000));

        System.out.println("🔹 Original List:");
        employees.forEach(System.out::println);

        // -------------------------------
        // Sort by Name (Alphabetically)
        // -------------------------------
        employees.sort((e1, e2) -> e1.getName().compareToIgnoreCase(e2.getName()));
        System.out.println("\n🔹 Sorted by Name (Alphabetically):");
        employees.forEach(System.out::println);

        // -------------------------------
        // Sort by Age (Ascending)
        // -------------------------------
        employees.sort((e1, e2) -> Integer.compare(e1.getAge(), e2.getAge()));
        System.out.println("\n🔹 Sorted by Age (Ascending):");
        employees.forEach(System.out::println);

        // -------------------------------
        // Sort by Salary (Descending)
        // -------------------------------
        employees.sort((e1, e2) -> Double.compare(e2.getSalary(), e1.getSalary()));
        System.out.println("\n🔹 Sorted by Salary (Descending):");
        employees.forEach(System.out::println);
    }
}





import java.util.*;  
import java.util.stream.*;  // Import Stream API classes

// Student class with name and marks fields
class Student {
    private String name;
    private double marks;

    // Constructor
    public Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    // Getters
    public String getName() { return name; }
    public double getMarks() { return marks; }

    // To display student details (optional)
    @Override
    public String toString() {
        return String.format("Name: %-10s | Marks: %.2f", name, marks);
    }
}

public class FilterAndSortStudents {
    public static void main(String[] args) {

        // Step 1: Create a list of Student objects
        List<Student> students = Arrays.asList(
            new Student("Ashish", 82.5),
            new Student("Smaran", 74.0),
            new Student("Vaibhav", 91.0),
            new Student("Ritika", 67.5),
            new Student("Karan", 88.0)
        );

        System.out.println("🔹 Original Student List:");
        students.forEach(System.out::println);

        // Step 2: Filter students with marks > 75%
        // Step 3: Sort by marks (Descending order)
        // Step 4: Map to names and display
        System.out.println("\n🔹 Students Scoring Above 75% (Sorted by Marks):");

        students.stream()                                  // Convert list to stream
                .filter(s -> s.getMarks() > 75)            // Keep only those with marks > 75
                .sorted((s1, s2) -> Double.compare(s2.getMarks(), s1.getMarks())) // Sort descending
                .map(Student::getName)                     // Extract only student names
                .forEach(System.out::println);             // Print names
    }
}








import java.util.*;
import java.util.stream.*;

// Product class with name, price, and category
class Product {
    private String name;
    private double price;
    private String category;

    // Constructor
    public Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    // Getters
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }

    // To display product details
    @Override
    public String toString() {
        return String.format("%-10s | %-10s | %.2f", name, category, price);
    }
}

public class StreamProductOperations {
    public static void main(String[] args) {

        // Step 1: Create a list of Product objects
        List<Product> products = Arrays.asList(
            new Product("Laptop", 80000, "Electronics"),
            new Product("Phone", 60000, "Electronics"),
            new Product("TV", 55000, "Electronics"),
            new Product("Shirt", 1500, "Clothing"),
            new Product("Jeans", 2500, "Clothing"),
            new Product("Jacket", 4000, "Clothing"),
            new Product("Bread", 40, "Grocery"),
            new Product("Milk", 60, "Grocery"),
            new Product("Cheese", 120, "Grocery")
        );

        System.out.println("🔹 Product Dataset:");
        products.forEach(System.out::println);

        // ------------------------------------------------
        // Step 2: Group products by category
        // ------------------------------------------------
        Map<String, List<Product>> groupedByCategory =
                products.stream()
                        .collect(Collectors.groupingBy(Product::getCategory));

        System.out.println("\n🔹 Grouped by Category:");
        groupedByCategory.forEach((category, list) -> {
            System.out.println(category + ": " + list);
        });

        // ------------------------------------------------
        // Step 3: Find the most expensive product in each category
        // ------------------------------------------------
        Map<String, Optional<Product>> mostExpensiveByCategory =
                products.stream()
                        .collect(Collectors.groupingBy(
                                Product::getCategory,
                                Collectors.maxBy(Comparator.comparingDouble(Product::getPrice))
                        ));

        System.out.println("\n🔹 Most Expensive Product in Each Category:");
        mostExpensiveByCategory.forEach((category, product) -> {
            System.out.println(category + " -> " + product.orElse(null));
        });

        // ------------------------------------------------
        // Step 4: Calculate the average price of all products
        // ------------------------------------------------
        double averagePrice = products.stream()
                .collect(Collectors.averagingDouble(Product::getPrice));

        System.out.printf("\n🔹 Average Price of All Products: ₹%.2f\n", averagePrice);
    }
}



