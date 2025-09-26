package application;
import dao.LibraryDAO;
import entity.*;

import java.time.LocalDate;

public class App {
    public static void main(String[] args) {
        LibraryDAO dao = new LibraryDAO();

        // Create Author + Biography
        Author author = new Author();
        author.setName("George Orwell");

        Biography bio = new Biography();
        bio.setText("Author of 1984 and Animal Farm.");
        bio.setAuthor(author);
        author.setBiography(bio);

        dao.save(author);

        // Create Books
        EBook ebook = new EBook();
        ebook.setTitle("1984 (EBook)");
        ebook.setDownloadUrl("http://ebooks.com/1984");
        dao.save(ebook);

        PrintedBook pbook = new PrintedBook();
        pbook.setTitle("Animal Farm (Printed)");
        pbook.setNumberOfPages(112);
        dao.save(pbook);

        // Create Student
        Student student = new Student();
        student.setName("Alice");
        dao.save(student);

        // BorrowedBook entry
        BorrowedBook borrowed = new BorrowedBook();
        borrowed.setStudent(student);
        borrowed.setBook(ebook);
        borrowed.setBorrowDate(LocalDate.now());

        dao.save(borrowed);

        System.out.println("Sample data inserted successfully!");
        dao.close();
    }
}
