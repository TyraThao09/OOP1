package OOP1_Exercise1_Solution;

import java.util.Scanner;

public class Processor {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BookList bookList = new BookList();

        while (true) {
            System.out.println("""
                               0. Exit
                               1. Add new book
                               2. Update book by ID
                               3. Delete book by ID
                               4. Find book by ID
                               5. Display all books
                               Choose an option: """);

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.println("Choose book type: \n1. TextBook \n2. ReferenceBook");
                    int bookType = scanner.nextInt();
                    scanner.nextLine();

                    switch (bookType) {
                        case 1 -> {
                            TextBook tb = new TextBook() {
                            };
                            bookList.addBook(tb);
                        }
                        case 2 -> {
                            ReferenceBook rb = new ReferenceBook();
                            bookList.addBook(rb);
                        }
                        default ->
                            System.out.println("Invalid option.");
                    }
                }

                case 2 -> {
                    System.out.print("Enter book ID to update: ");
                    String updateId = scanner.nextLine();
                    bookList.updateBook(updateId);
                }

                case 3 -> {
                    System.out.print("Enter book ID to delete: ");
                    String deleteId = scanner.nextLine();
                    bookList.deleteBookById(deleteId);
                }

                case 4 -> {
                    System.out.print("Enter book ID to find: ");
                    String findId = scanner.nextLine();
                    Book foundBook = bookList.findBookById(findId);
                    if (foundBook != null) {
                        foundBook.displayBook();
                    }
                }

                case 5 ->
                    bookList.displayAllBooks();

                case 0 -> {
                    System.out.println("Exit");
                    scanner.close();
                    return;
                }

                default ->
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
