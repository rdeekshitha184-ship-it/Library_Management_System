import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// MODULE 1 - Collections & Framework
// MODULE 2 - String Handling
public class BookManager {

    // ADD a book to database
    public void addBook(String title, String author, double price) {
        // MODULE 2 - String validation
        if (title == null || title.trim().isEmpty()) {
            System.out.println("Title cannot be empty!");
            return;
        }
        if (author == null || author.trim().isEmpty()) {
            System.out.println("Author cannot be empty!");
            return;
        }
        // Convert to proper case using String methods
        title = title.trim();
        author = author.trim();

        Connection conn = DBConnection.getConnection();
        try {
            String sql = "INSERT INTO books (title, author, price) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, title);
            ps.setString(2, author);
            ps.setDouble(3, price);
            ps.executeUpdate();
            System.out.println("Book added successfully!");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // GET all books using ArrayList (MODULE 1 - Collections)
    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        Connection conn = DBConnection.getConnection();
        try {
            String sql = "SELECT * FROM books";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                books.add(new Book(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getDouble("price")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return books;
    }

    // SEARCH book by title (MODULE 2 - String Handling)
    public List<Book> searchBook(String keyword) {
        List<Book> result = new ArrayList<>();
        List<Book> allBooks = getAllBooks();
        for (Book b : allBooks) {
            // String contains() method - Module 2
            if (b.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(b);
            }
        }
        return result;
    }

    // DELETE a book
    public void deleteBook(int id) {
        Connection conn = DBConnection.getConnection();
        try {
            String sql = "DELETE FROM books WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Book deleted successfully!");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}