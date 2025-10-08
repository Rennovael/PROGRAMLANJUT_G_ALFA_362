// Library.java
public class Library {
    private Book book;
    private String location;

    // Getter & Setter (Encapsulate Field)
    public Book getBook() {
        return book;
    }
    public void setBook(Book book) {
        this.book = book;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }

    public void showLibraryInfo() {
        System.out.println("Lokasi Perpustakaan : " + location);
        System.out.println("Informasi Buku : ");
        book.displayInfo();
    }
}
