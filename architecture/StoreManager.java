import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * Manages the online store.
 */
public class StoreManager {

    private List<String> itemNames = new ArrayList<>();
    private List<Double> itemPrices = new ArrayList<>();
    private List<Integer> itemQuantities = new ArrayList<>();
    private String customerName;
    private String customerEmail;

    private double usdToAznRate;
    private String logFilePath;
    private String smtpServer;
    private int ordersProcessedToday;
    private Map<String, String> userPasswords = new HashMap<>();

    public StoreManager(String customerName, String customerEmail) {
        this.customerName = customerName;
        this.customerEmail = customerEmail;
    }

    public void startup() {
        usdToAznRate = 1.70;
        logFilePath = "store.log";
        smtpServer = "smtp.example.com";
        ordersProcessedToday = 0;
        userPasswords.clear();
        System.out.println("System started at " + LocalDateTime.now());
    }

    public void addItem(String name, double price, int quantity) {
        itemNames.add(name);
        itemPrices.add(price);
        itemQuantities.add(quantity);
    }

    public double checkout(String discountCode) {
        if (!customerEmail.matches("^[\\w.+-]+@[\\w-]+\\.[\\w.]+$")) {
            System.out.println("Invalid email!");
            return -1;
        }

        double total = 0;
        for (int i = 0; i < itemNames.size(); i++) {
            total += itemPrices.get(i) * itemQuantities.get(i);
        }

        if (discountCode.equals("WINTER10")) {
            total = total * 0.90;
        } else if (discountCode.equals("STUDENT")) {
            total = total * 0.85;
        }

        String invoice = "INVOICE for " + customerName + "\n";
        for (int i = 0; i < itemNames.size(); i++) {
            invoice += itemNames.get(i) + " x" + itemQuantities.get(i)
                    + " = " + (itemPrices.get(i) * itemQuantities.get(i)) + "\n";
        }
        invoice += "TOTAL: " + total + " USD (" + convertUsdToAzn(total) + " AZN)\n";
        System.out.println(invoice);

        System.out.println("Connecting to " + smtpServer + "...");
        System.out.println("Sending invoice to " + customerEmail);

        try (FileWriter fw = new FileWriter(logFilePath, true)) {
            fw.write(LocalDateTime.now() + " ORDER " + customerEmail + " " + total + "\n");
        } catch (IOException e) {
            System.out.println("Could not write log");
        }

        ordersProcessedToday++;
        return total;
    }

    public void handle(int action, String arg) {
        switch (action) {
            case 1:
                System.out.println("Connecting to " + smtpServer + "...");
                System.out.println("Sending email: " + arg);
                break;
            case 2:
                try (FileWriter fw = new FileWriter(logFilePath, true)) {
                    fw.write(LocalDateTime.now() + " " + arg + "\n");
                } catch (IOException e) {
                    System.out.println("Could not write log");
                }
                break;
            case 3:
                System.out.println(arg.toUpperCase());
                break;
            case 4:
                userPasswords.put(arg, generatePassword(8));
                break;
            default:
                System.out.println("Unknown action");
        }
    }

    public void printItemStatistics() {
        System.out.println("Number of items: " + itemNames.size());

        double sum = 0;
        for (double p : itemPrices) {
            sum += p;
        }
        System.out.println("Average price: " + (sum / itemPrices.size()));

        try (FileWriter fw = new FileWriter("items_backup.txt")) {
            for (String name : itemNames) {
                fw.write(name + "\n");
            }
        } catch (IOException e) {
            System.out.println("Backup failed");
        }
    }

    public double convertUsdToAzn(double usd) {
        return usd * usdToAznRate;
    }

    public void registerUser(String username) {
        userPasswords.put(username, generatePassword(10));
        System.out.println("User " + username + " registered");
    }

    public String generatePassword(int length) {
        String chars = "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnpqrstuvwxyz23456789";
        Random rnd = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(rnd.nextInt(chars.length())));
        }
        return sb.toString();
    }

    public boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
    }

    public long daysUntilNewYear() {
        LocalDate today = LocalDate.now();
        LocalDate newYear = LocalDate.of(today.getYear() + 1, 1, 1);
        return ChronoUnit.DAYS.between(today, newYear);
    }

    public double celsiusToFahrenheit(double c) {
        return c * 9 / 5 + 32;
    }

    public String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    public int getOrdersProcessedToday() {
        return ordersProcessedToday;
    }

    public static void main(String[] args) {
        StoreManager store = new StoreManager("Aysel Mammadova", "aysel@example.com");
        store.startup();
        store.addItem("Notebook", 3.50, 4);
        store.addItem("Pen", 1.20, 10);
        store.checkout("STUDENT");
        store.handle(2, "Daily check done");
        store.registerUser("aysel");
        store.printItemStatistics();
        System.out.println("Days until New Year: " + store.daysUntilNewYear());
        System.out.println("Orders today: " + store.getOrdersProcessedToday());
    }
}
