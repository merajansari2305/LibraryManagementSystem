package LibraryManagementSystem.src;

import java.util.Scanner;

public class LibraryManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BookDAO bookDAO = new BookDAO();
        UserDAO userDAO = new UserDAO();
        TransactionDAO transactionDAO = new TransactionDAO();

        int choice;

        do {

            System.out.println("\n====================================");
            System.out.println("     LIBRARY MANAGEMENT SYSTEM");
            System.out.println("====================================");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Update Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Register User");
            System.out.println("6. View Users");
            System.out.println("7. Borrow Book");
            System.out.println("8. Return Book");
            System.out.println("9. View Transactions");
            System.out.println("10. Delete User");
            System.out.println("11. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    Book newBook = new Book(title, author);

                    bookDAO.addBook(newBook);

                    break;

                case 2:

                    bookDAO.viewBooks();

                    break;

                case 3:

                    System.out.print("Enter Book ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    Book book = bookDAO.searchBook(updateId);

                    if (book == null) {

                        System.out.println("Book Not Found.");
                        break;
                    }

                    System.out.print("New Title: ");
                    book.setTitle(sc.nextLine());

                    System.out.print("New Author: ");
                    book.setAuthor(sc.nextLine());

                    bookDAO.updateBook(book);

                    break;

                case 4:

                    System.out.print("Enter Book ID: ");
                    int deleteId = sc.nextInt();

                    bookDAO.deleteBook(deleteId);

                    break;

                case 5:

                    sc.nextLine();

                    System.out.print("Enter User Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    User user = new User(name, email);

                    userDAO.addUser(user);

                    break;

                case 6:

                    userDAO.viewUsers();

                    break;

                case 7:

                    System.out.print("Enter Book ID: ");
                    int bookId = sc.nextInt();

                    System.out.print("Enter User ID: ");
                    int userId = sc.nextInt();

                    transactionDAO.borrowBook(bookId, userId);

                    break;

                case 8:

                    System.out.print("Enter Book ID: ");
                    int returnBook = sc.nextInt();

                    transactionDAO.returnBook(returnBook);

                    break;

                case 9:

                    transactionDAO.viewTransactions();

                    break;

                case 10:

                    System.out.print("Enter User ID: ");
                    int userDelete = sc.nextInt();

                    userDAO.deleteUser(userDelete);

                    break;

                case 11:

                    System.out.println("\nThank You for Using Library Management System.");

                    break;

                default:

                    System.out.println("Invalid Choice.");
            }

        } while (choice != 11);

        sc.close();
    }
}