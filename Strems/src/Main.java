import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        // ==========================
        // STUDENT STREAM EXAMPLES
        // ==========================
        System.out.println("===== STUDENT STREAM EXAMPLES =====");

        List<Student> students = Arrays.asList(
                new Student("Alice", 20, "Computer Science"),
                new Student("Bob", 22, "Mathematics"),
                new Student("Charlie", 19, "Physics"),
                new Student("Diana", 21, "Computer Science"),
                new Student("Eve", 23, "Mathematics")
        );

        System.out.println("\nStudents older than 20:");
        students.stream()
                .filter(s -> s.getAge() > 20)
                .forEach(System.out::println);

        System.out.println("\nNames in Uppercase:");
        students.stream()
                .map(s -> s.getName().toUpperCase())
                .forEach(System.out::println);

        System.out.println("\nComputer Science Students:");
        students.stream()
                .filter(s -> s.getMajor().equals("Computer Science"))
                .forEach(System.out::println);

        System.out.println("\nStudents aged between 20 and 22:");
        students.stream()
                .filter(s -> s.getAge() >= 20 && s.getAge() <= 22)
                .map(Student::getName)
                .forEach(System.out::println);

        // ==========================
        // SALES STREAM EXAMPLES
        // ==========================
        System.out.println("\n\n===== SALES STREAM EXAMPLES =====");

        List<Sale> sales = Arrays.asList(
                new Sale("Laptop", "North", 1200.0, LocalDate.of(2024, 1, 15)),
                new Sale("Phone", "South", 800.0, LocalDate.of(2024, 1, 20)),
                new Sale("Laptop", "South", 1300.0, LocalDate.of(2024, 2, 10)),
                new Sale("Tablet", "North", 600.0, LocalDate.of(2024, 2, 15)),
                new Sale("Phone", "North", 850.0, LocalDate.of(2024, 3, 5))
        );

        double totalSales = sales.stream()
                .mapToDouble(Sale::getAmount)
                .sum();

        System.out.println("\nTotal Sales Amount = $" + totalSales);

        double highestSale = sales.stream()
                .mapToDouble(Sale::getAmount)
                .max()
                .orElse(0);

        System.out.println("Highest Sale = $" + highestSale);

        System.out.println("\nSales Total by Region:");

        Map<String, Double> regionTotals = sales.stream()
                .collect(Collectors.groupingBy(
                        Sale::getRegion,
                        Collectors.summingDouble(Sale::getAmount)
                ));

        regionTotals.forEach((region, total) ->
                System.out.println(region + " : $" + total));

        System.out.println("\nProducts Sold Over $1000:");

        sales.stream()
                .filter(s -> s.getAmount() > 1000)
                .map(Sale::getProduct)
                .forEach(System.out::println);

        System.out.println("\nAverage Sale Amount Per Product:");

        Map<String, Double> averageSales = sales.stream()
                .collect(Collectors.groupingBy(
                        Sale::getProduct,
                        Collectors.averagingDouble(Sale::getAmount)
                ));

        averageSales.forEach((product, avg) ->
                System.out.println(product + " : $" + avg));

        Sale latestSale = sales.stream()
                .max(Comparator.comparing(Sale::getDate))
                .orElse(null);

        System.out.println("\nMost Recent Sale:");
        System.out.println(latestSale);

        // ==========================
        // TEXT PROCESSING
        // ==========================
        System.out.println("\n\n===== TEXT PROCESSING =====");

        List<String> sentences = Arrays.asList(
                "Java streams are powerful and flexible",
                "Streams make data processing easier",
                "Java programming with streams is fun",
                "Data processing and manipulation with Java"
        );

        System.out.println("\nUnique Words:");

        Set<String> uniqueWords = sentences.stream()
                .flatMap(sentence -> Arrays.stream(sentence.toLowerCase().split("\\s+")))
                .collect(Collectors.toSet());

        uniqueWords.forEach(System.out::println);

        System.out.println("\nWord Frequency:");

        Map<String, Long> frequency = sentences.stream()
                .flatMap(sentence -> Arrays.stream(sentence.toLowerCase().split("\\s+")))
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()));

        frequency.forEach((word, count) ->
                System.out.println(word + " = " + count));

        System.out.println("\nTop 5 Most Common Words:");

        frequency.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(5)
                .forEach(System.out::println);

        System.out.println("\nWords Appearing in More Than One Sentence:");

        Map<String, Long> sentenceOccurrences = sentences.stream()
                .map(sentence -> Arrays.stream(sentence.toLowerCase().split("\\s+"))
                        .distinct()
                        .collect(Collectors.toList()))
                .flatMap(List::stream)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()));

        sentenceOccurrences.entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .forEach(System.out::println);
    }
}

class Student {

    private String name;
    private int age;
    private String major;

    public Student(String name, int age, String major) {
        this.name = name;
        this.age = age;
        this.major = major;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getMajor() {
        return major;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + ", major='" + major + "'}";
    }
}

class Sale {

    private String product;
    private String region;
    private double amount;
    private LocalDate date;

    public Sale(String product, String region, double amount, LocalDate date) {
        this.product = product;
        this.region = region;
        this.amount = amount;
        this.date = date;
    }

    public String getProduct() {
        return product;
    }

    public String getRegion() {
        return region;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public String toString() {
        return product + " | " + region + " | $" + amount + " | " + date;
    }
}