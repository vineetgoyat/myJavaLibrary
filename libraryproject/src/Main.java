import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = new Library();

        while (true) {

            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1 Add Book");
            System.out.println("2 View Books");
            System.out.println("3 Borrow Book");
            System.out.println("4 Return Book");
            System.out.println("5 Exit");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {

                System.out.print("Enter book id: ");
                int id = sc.nextInt();

                sc.nextLine();

                System.out.print("Enter title: ");
                String title = sc.nextLine();

                System.out.print("Enter author: ");
                String author = sc.nextLine();

                Book book = new Book(id, title, author);

                library.addBook(book);

            }

            else if (choice == 2) {

                library.viewBooks();

            }

            else if (choice == 3) {

                System.out.print("Enter book id: ");
                int id = sc.nextInt();

                library.borrowBook(id);

            }

            else if (choice == 4) {

                System.out.print("Enter book id: ");
                int id = sc.nextInt();

                library.returnBook(id);

            }

            else if (choice == 5) {

                System.out.println("Exiting program...");
                break;

            }

            else {

                System.out.println("Invalid choice");

            }

        }

        sc.close(); 
    }

}