// Main.java (Move Method dari MainApp)
public class Main {
    public static void main(String[] args) {
        Book book = new Book();
        book.setTitle("Refactoring Guru");
        book.setAuthor("Martin Fowler");
        book.setStock(10);
        book.setPrice(150000);

        Library library = new Library();
        library.setBook(book);
        library.setLocation("Universitas Muhammadiyah Malang");

        library.showLibraryInfo();
    }
}
