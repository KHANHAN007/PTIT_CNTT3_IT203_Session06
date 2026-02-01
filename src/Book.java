public class Book {
    private String title;
    private String author;
    private double price;

    public Book(String title, String author, double price){
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public void displayInfo() {
        System.out.println("Tên sách: " + title);
        System.out.println("Tác giả: " + author);
        System.out.println("Giá: " + price);
        System.out.println("--------------------");
    }

    static void main() {
        Book b1 = new Book("Lập trình Java", "Nguyễn Văn A", 120000);
        Book b2 = new Book("OOP Cơ Bản", "Trần Văn B", 95000);
        b1.displayInfo();
        b2.displayInfo();
    }
}
