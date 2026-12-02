/** Tests the Book class. */
public class Main
{
    /**
     * Creates three books and compares them with equals.
     *
     * @param args not used
     */
    public static void main(String[] args)
    {
        Book first = new Book("9780134685991", "Effective Java", "Joshua Bloch", 2018);
        Book sameIsbn = new Book("9780134685991", "Effective Java", "Joshua Bloch", 2018);
        Book another = new Book("9780132350884", "Clean Code", "Robert C. Martin", 2008);
        System.out.println(first);
        System.out.println("Same ISBN: " + first.equals(sameIsbn));
        System.out.println("Different ISBN: " + first.equals(another));

        // Default and copy constructors
        System.out.println("Default book: " + new Book());
        System.out.println("Copy of a null book: " + new Book((Book) null));
    }
}
