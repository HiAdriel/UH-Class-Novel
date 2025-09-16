public class Novel {
    String title;
    String author;
    int ISBN;
    double price;
    String genre;

    public Novel(String title, int ISBN, double price, String author, String genre) {
        this.title = title;

        this.author = author;
        this.ISBN = ISBN;
        this.price = price;

    }

    public void displayInfo() {
        System.out.println("Judul: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + ISBN);
        System.out.println("Harga: Rp " + price);
        System.out.println("Genre: " + genre);
        System.out.println("--------------------");
    }

}
