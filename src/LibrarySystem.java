// Martin Sahadad - Huvudklass för bibliotekssystemet med meny och samlingar

import java.util.ArrayList;
import java.util.Scanner;

public class LibrarySystem {

    private ArrayList<Book> books;
    private ArrayList<Magazine> magazines;
    private NetworkHelper network;
    private Scanner scanner;

    public LibrarySystem() {
        books = new ArrayList<Book>();
        magazines = new ArrayList<Magazine>();
        network = new NetworkHelper("http://10.151.168.5:3116");
        scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("=================================");
        System.out.println("   Välkommen till LibSys!      ");
        System.out.println("=================================");

        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Ditt val: ");

            switch (choice) {
                case 1: fetchBooks();     break;
                case 2: fetchMagazines(); break;
                case 3: printBooks();     break;
                case 4: printMagazines(); break;
                case 5: addBook();        break;
                case 6: addMagazine();    break;
                case 0:
                    System.out.println("Avslutar programmet. Hej då!");
                    running = false;
                    break;
                default:
                    System.out.println("Ogiltigt val, försök igen.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n-------- MENY --------");
        System.out.println("1. Hämta böcker från servern");
        System.out.println("2. Hämta tidningar från servern");
        System.out.println("3. Skriv ut böcker");
        System.out.println("4. Skriv ut tidningar");
        System.out.println("5. Lägg till en bok");
        System.out.println("6. Lägg till en tidning");
        System.out.println("0. Avsluta");
        System.out.println("----------------------");
    }

    private void fetchBooks() {
        System.out.println("\nHämtar böcker från servern...");
        String json = network.fetchData("/books");

        if (json.isEmpty()) {
            System.out.println("Kunde inte hämta data.");
            return;
        }

        books.clear();

        int arrayStart = json.indexOf("\"books\"");
        String booksJson = json.substring(arrayStart);
        String[] objects = JsonParser.splitObjects(booksJson);

        for (String obj : objects) {
            String id         = JsonParser.getValue("id", obj);
            String title      = JsonParser.getValue("title", obj);
            String author     = JsonParser.getValue("author", obj);
            String genre      = JsonParser.getValue("genre", obj);
            int pages         = Integer.parseInt(JsonParser.getValue("pages", obj));
            boolean available = Boolean.parseBoolean(JsonParser.getValue("isAvailable", obj));

            books.add(new Book(id, title, author, genre, pages, available));
        }

        System.out.println("Hämtade " + books.size() + " böcker.");
    }

    private void fetchMagazines() {
        System.out.println("\nHämtar tidningar från servern...");
        String json = network.fetchData("/magazines");

        if (json.isEmpty()) {
            System.out.println("Kunde inte hämta data.");
            return;
        }

        magazines.clear();

        int arrayStart = json.indexOf("\"magazines\"");
        String magJson = json.substring(arrayStart);
        String[] objects = JsonParser.splitObjects(magJson);

        for (String obj : objects) {
            String id           = JsonParser.getValue("id", obj);
            String title        = JsonParser.getValue("title", obj);
            int issueNumber     = Integer.parseInt(JsonParser.getValue("issueNumber", obj));
            String category     = JsonParser.getValue("category", obj);
            int publishedYear   = Integer.parseInt(JsonParser.getValue("publishedYear", obj));
            boolean available   = Boolean.parseBoolean(JsonParser.getValue("isAvailable", obj));

            magazines.add(new Magazine(id, title, issueNumber, category, publishedYear, available));
        }

        System.out.println("Hämtade " + magazines.size() + " tidningar.");
    }

    private void printBooks() {
        System.out.println("\nBÖCKER I SAMLINGEN (" + books.size() + " st):");
        if (books.isEmpty()) {
            System.out.println("(Inga böcker hämtade ännu)");
        } else {
            for (Book b : books) {
                System.out.println(b);
            }
        }
    }

    private void printMagazines() {
        System.out.println("\nTIDNINGAR I SAMLINGEN (" + magazines.size() + " st):");
        if (magazines.isEmpty()) {
            System.out.println("(Inga tidningar hämtade ännu)");
        } else {
            for (Magazine m : magazines) {
                System.out.println(m);
            }
        }
    }

    private void addBook() {
        System.out.println("\nLÄGG TILL BOK");
        String id     = String.valueOf(books.size() + 1);
        String title  = readString("Titel: ");
        String author = readString("Författare: ");
        String genre  = readString("Genre: ");
        int pages     = readInt("Antal sidor: ");

        Book newBook = new Book(id, title, author, genre, pages, true);
        books.add(newBook);

        System.out.println("Boken lades till!");
        System.out.println(newBook);
    }

    private void addMagazine() {
        System.out.println("\nLÄGG TILL TIDNING");
        String id         = String.valueOf(magazines.size() + 1);
        String title      = readString("Titel: ");
        int issueNumber   = readInt("Nummer: ");
        String category   = readString("Kategori: ");
        int publishedYear = readInt("Publiceringsår: ");

        Magazine newMag = new Magazine(id, title, issueNumber, category, publishedYear, true);
        magazines.add(newMag);

        System.out.println("Tidningen lades till!");
        System.out.println(newMag);
    }

    private String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Ange ett heltal: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }
}