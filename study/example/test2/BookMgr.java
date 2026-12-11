package example.test2;

public class BookMgr {
    private Book[] booklist;

    public BookMgr(Book[] booklist) {
        this.booklist = booklist;
    }

    public Book[] printBookList() {
        return booklist;
    }

    public void printTotalPrice() {
        int totalPrice = 0;
        for (Book book : booklist) {
            totalPrice += book.getPrice();
        }
        System.out.println(totalPrice);
    }

    public void printBooklist() {
        for (Book book : booklist) {
            System.out.println(book.getTitle() + " " + book.getPrice());
        }
    }
}
