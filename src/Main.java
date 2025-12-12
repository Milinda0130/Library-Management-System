import java.util.Scanner;
import models.Book;
import models.User;
import patterns.addons.FeaturedBook;
import patterns.creation.BookBuilder;
import patterns.ops.*;
import services.BookService;
import services.NotificationService;
import services.UserService;

public class Main {
    private static BookService bookService = new BookService();
    private static UserService userService = new UserService();
    private static NotificationService notificationService = new NotificationService();
    private static CommandInvoker invoker = new CommandInvoker();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        seedData();

        while (true) {
            printMenu();
            System.out.print("Enter choice: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    handleBorrow();
                    break;
                case "2":
                    handleReturn();
                    break;
                case "3":
                    handleReserve();
                    break;
                case "4":
                    listBooks();
                    break;
                case "5":
                    listUsers();
                    break;
                case "6":
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
            System.out.println();
        }
    }

    private static void seedData() {
        System.out.println("Seeding data...");
        Book b1 = new BookBuilder().setId("B001").setTitle("Design Patterns").setAuthor("GoF").build();
        Book b2 = new BookBuilder().setId("B002").setTitle("Clean Code").setAuthor("Uncle Bob").build();
        Book b3 = new BookBuilder().setId("B003").setTitle("Refactoring").setAuthor("Fowler").build();

       
        bookService.addBook(new FeaturedBook(b1));
        bookService.addBook(b2);
        bookService.addBook(b3);

        User u1 = new User("U001", "Milinda", "Student");
        User u2 = new User("U002", "Comuting", "Faculty");
        User u3 = new User("U003", "Prabhath", "Guest");

        userService.addUser(u1);
        userService.addUser(u2);
        userService.addUser(u3);

        notificationService.registerObserver(u1);
        notificationService.registerObserver(u2);

        notificationService.notifyObservers("System started with new books!");
    }

    private static void printMenu() {
        System.out.println("--- SLMS Menu ---");
        System.out.println("1. Borrow Book");
        System.out.println("2. Return Book");
        System.out.println("3. Reserve Book");
        System.out.println("4. List Books");
        System.out.println("5. List Users");
        System.out.println("6. Exit");
    }

    private static void handleBorrow() {
        System.out.print("Enter User ID: ");
        String uid = scanner.nextLine();
        User user = userService.findUser(uid);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        System.out.print("Enter Book ID: ");
        String bid = scanner.nextLine();
        Book book = bookService.findBook(bid);
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        Command command = new BorrowBookCommand(book, user);
        invoker.executeCommand(command);
    }

    private static void handleReturn() {
        System.out.print("Enter User ID: ");
        String uid = scanner.nextLine();
        User user = userService.findUser(uid);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        System.out.print("Enter Book ID: ");
        String bid = scanner.nextLine();
        Book book = bookService.findBook(bid);
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        System.out.print("Days overdue (0 for on time): ");
        int days = 0;
        try {
            days = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            days = 0;
        }

        Command command = new ReturnBookCommand(book, user, days);
        invoker.executeCommand(command);
    }

    private static void handleReserve() {
        System.out.print("Enter User ID: ");
        String uid = scanner.nextLine();
        User user = userService.findUser(uid);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        System.out.print("Enter Book ID: ");
        String bid = scanner.nextLine();
        Book book = bookService.findBook(bid);
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        Command command = new ReserveBookCommand(book, user);
        invoker.executeCommand(command);
    }

    private static void listBooks() {
        System.out.println("Books in Library:");
        for (Book b : bookService.getAllBooks()) {
            System.out.println(b);
        }
    }

    private static void listUsers() {
        System.out.println("Registered Users:");
       
        System.out.println("(Feature pending: List All Users)");
    }
}
