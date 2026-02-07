package OOP1_Exercise1_Solution;

import java.util.Date;
import java.util.Scanner;

public class ReferenceBook extends Book {

    private double tax;

    public ReferenceBook(String bookId, String publisher, Date entryDate, double unitPrice, double quantity, double tax) {
        super(bookId, publisher, entryDate, unitPrice, quantity);
        this.tax = tax;
    }

    public ReferenceBook() {
    }

    public double getTax() {
        return tax;
    }

    public void setTax(double tax) {
        this.tax = tax;
    }

    @Override
    public void addBook() {
        Scanner scanner = new Scanner(System.in);
        super.addBook();
        System.out.print("Enter Tax: ");
        tax = Double.parseDouble(scanner.nextLine());
    }

    @Override
    public void updateBook(String id) {
        Scanner scanner = new Scanner(System.in);
        super.updateBook(id);
        System.out.print("Enter new Tax: ");
        tax = Double.parseDouble(scanner.nextLine());
    }

    @Override
    public void displayBook() {
        super.displayBook();
        System.out.println("Tax: " + tax);
    }
}
