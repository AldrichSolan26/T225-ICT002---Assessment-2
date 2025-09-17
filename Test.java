import java.util.Scanner;
import java.util.ArrayList;

public class Test {
    public static void main(String[] args) {
        Scanner In = new Scanner(System.in);
        ArrayList<Book> checkOutBooks = new ArrayList<>();
        Book[] library = {
                new Book("The Silent Patient", "A psychological thriller about a woman's act of violence", 12.00,
                        Genre.FICTION),
                new Book("The Midnight Library", "Practical strategies to build good habits and break bad ones", 14.00,
                        Genre.FICTION),
                new Book("Sapiens", "A brief history of humankind from acience to modern times", 18.00,
                        Genre.NON_FICTION),
                new Book("Atomic Habits", "Practical strategies to build good habits and break bad ones", 16.00,
                        Genre.NON_FICTION),
                new Book("Gone Girl", "A suspenseful story of a woman's disappearance", 13.00, Genre.MYSTERY),
                new Book("The Girl with the Dragon Tattoo", "A gripping mystery thriller set in Sweden", 15.00,
                        Genre.MYSTERY),
                new Book("A Brief History of Time",
                        "A gripping mystery thriller set in SwedenStephen HAwking's exploration of space and time.",
                        17.00, Genre.SCIENCE),
                new Book("Cosmos", "Carl Sagan's insights into the universe", 16.00, Genre.CHILDREN),
                new Book("Harry Potter and the Sorcerer's Stone", "A magical journey begins", 10.00, Genre.CHILDREN),
        };
        while (true) {

            System.out.println("1. Browse books");
            System.out.println("2. Check out");
            int choice = In.nextInt();
            String space = In.nextLine();
            if (choice == 1) {
                System.out.println("Which genre of book you wanna see?");
                System.out.println("Please enter the genre:");
                String genre = In.nextLine();
                ArrayList<Book> books = new ArrayList<>();
                for (Book i : library) {
                    if (genre.equalsIgnoreCase(i.getGenre().toString())) {
                        books.add(i);
                    }
                }
                if (!books.isEmpty()) {
                    boolean k = true;
                    while (k) {
                        for (Book e : books) {
                            System.out.println(e);
                        }
                        System.out.println("Which book you want to select?");
                        String title = In.nextLine();
                        boolean found = false;
                        for (Book b : books) {
                            if (b.getTitle().equalsIgnoreCase(title)) {
                                System.out.println("You have selected " + b.getTitle());
                                System.out.println("How many books you want to check out");
                                int quantity = In.nextInt();
                                if (quantity > 0) {
                                    System.out.println("You have added " + quantity + " The book: " + b.getTitle()
                                            + " in your inventory");
                                    for (int i = 0; i < quantity; i++) {
                                        checkOutBooks.add(b);
                                    }
                                } else {
                                    System.out.println("Invalid quantity");
                                }
                                found = true;
                                k = false;
                                String space1 = In.nextLine();
                                break;
                            }
                        }
                        if (!found) {
                            System.out.println("Invalid title");
                        }
                    }
                } else {
                    System.out.println("Invalid genre");
                }
            } else if (choice == 2) {
                System.out.println("Invoice Summary:");
                System.out.println("------------------------------------------------------------------");
                System.out.println("--");
                
                Book fiction = new Book(null, null, choice, null),
                        nonfiction = new Book(null, null, choice, null),
                        mystery = new Book(null, null, choice, null),
                        children = new Book(null, null, choice, null),
                        science = new Book(null, null, choice, null);
                int qtyFiction = 0, qtyNonFiction = 0, qtyMystery = 0, qtyChildren = 0, qtyScience = 0;
                for (Book i : checkOutBooks) {
                    if (i.getGenre().equals(Genre.FICTION)) {
                        fiction = i;
                        qtyFiction+=1;
                        
                    } else if (i.getGenre().equals(Genre.NON_FICTION)) {
                        nonfiction = i;
                        qtyNonFiction+=1;
                    } else if (i.getGenre().equals(Genre.SCIENCE)) {
                        science = i;
                        qtyScience+=1;
                    } else if (i.getGenre().equals(Genre.CHILDREN)) {
                        children = i;
                        qtyChildren+=1;
                    } else {
                        mystery = i;
                        qtyMystery+=1;

                    }
                }
                double Total= qtyFiction * fiction.getPrice()+ qtyNonFiction * nonfiction.getPrice() + qtyMystery * mystery.getPrice() + qtyScience * science.getPrice() + qtyChildren * children.getPrice();
                // Print header
                System.out.printf("%-15s | %-35s | %-3s | %-8s%n", "Genre", "Title", "Qty", "Subtotal");
                System.out.println("Subtotal");
                System.out.println("--------------------------------------------------------------------------");

                // Print each genre if at least one book was checked out
                if (qtyFiction > 0) {
                    System.out.printf("%-15s | %-35s | %-3d | $%-7.2f%n", "Fiction", fiction.getTitle(), qtyFiction, qtyFiction * fiction.getPrice());
                }
                if (qtyNonFiction > 0) {
                    System.out.printf("%-15s | %-35s | %-3d | $%-7.2f%n", "Non-fiction", nonfiction.getTitle(), qtyNonFiction, qtyNonFiction * nonfiction.getPrice());
                }
                if (qtyMystery > 0) {
                    System.out.printf("%-15s | %-35s | %-3d | $%-7.2f%n", "Mystery", mystery.getTitle(), qtyMystery, qtyMystery * mystery.getPrice());
                }
                if (qtyScience > 0) {
                    System.out.printf("%-15s | %-35s | %-3d | $%-7.2f%n", "Science", science.getTitle(), qtyScience, qtyScience * science.getPrice());
                }
                if (qtyChildren > 0) {
                    System.out.printf("%-15s | %-35s | %-3d | $%-7.2f%n", "Children", children.getTitle(), qtyChildren, qtyChildren * children.getPrice());
                }
                System.out.println("-");
                System.out.println("Total Amout Due: $"+Total  );
                System.out.println("Thank you for shopping with us");
                break;
            }
        }
    }
}

enum Genre {
    FICTION,
    NON_FICTION,
    MYSTERY,
    SCIENCE,
    CHILDREN
}

class Book {
    private String title;
    private String description;
    private double price;
    private Genre genre;

    Book(String title, String description, double price, Genre genre) {
        this.title = title;
        this.description = description;
        this.price = price;
        this.genre = genre;
    }

    public String getTitle() {
        return this.title;
    }

    public String getDescription() {
        return this.description;
    }

    public Genre getGenre() {
        return this.genre;
    }

    public double getPrice() {
        return this.price;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String toString() {
        return "Title : " + this.title + " |Genre: " + this.genre + " |Price: " + this.price + " |Description: "
                + this.description;
    }
}