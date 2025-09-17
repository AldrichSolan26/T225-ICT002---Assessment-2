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
            System.out.println("Which genre of book you wanna see?");
            System.out.println("Please enter the genre:");
            String genre = In.nextLine();
            ArrayList<Book> books = new ArrayList<>();
            for (Book i : library){
                if(genre.equalsIgnoreCase(i.getGenre().toString())){
                    books.add(i);
                } 
            }
            if(!books.isEmpty()){
                System.out.println(books);
                System.out.println("Which book you want to select?");
                String title = In.nextLine();
                for(Book i : library){
                    if(title.equalsIgnoreCase(i.getTitle())){
                        for(Book b : books){
                            if(b.getTitle().equalsIgnoreCase(title)){
                                System.out.println("You have selected " + b.getTitle());
                                }
                            }
                    }
                }
                
            } else{
                System.out.println("Invalid genre");
            }
        }

}}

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