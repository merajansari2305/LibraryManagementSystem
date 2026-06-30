package LibraryManagementSystem.src;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    private Connection conn;

    public BookDAO() {
        conn = DBConnection.getConnection();
    }

    // ==========================
    // Add Book
    // ==========================
    public void addBook(Book book) {

        String sql = "INSERT INTO books(title, author, available) VALUES (?, ?, ?)";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setBoolean(3, true);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("\nBook Added Successfully!");

        } catch (SQLException e) {

            e.printStackTrace();

        }
    }

    // ==========================
    // View All Books
    // ==========================
    public void viewBooks() {

        String sql = "SELECT * FROM books";

        try {

            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("\n========== BOOK LIST ==========");

            while (rs.next()) {

                System.out.println("-----------------------------");

                System.out.println("ID        : " + rs.getInt("id"));
                System.out.println("Title     : " + rs.getString("title"));
                System.out.println("Author    : " + rs.getString("author"));
                System.out.println("Available : " +
                        (rs.getBoolean("available") ? "Yes" : "No"));
            }

        } catch (SQLException e) {

            e.printStackTrace();

        }
    }

    // ==========================
    // Search Book by ID
    // ==========================
    public Book searchBook(int id) {

        String sql = "SELECT * FROM books WHERE id=?";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Book book = new Book();

                book.setId(rs.getInt("id"));
                book.setTitle(rs.getString("title"));
                book.setAuthor(rs.getString("author"));
                book.setAvailable(rs.getBoolean("available"));

                return book;
            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return null;
    }

    // ==========================
    // Update Book
    // ==========================
    public void updateBook(Book book) {

        String sql =
                "UPDATE books SET title=?, author=?, available=? WHERE id=?";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setBoolean(3, book.isAvailable());
            ps.setInt(4, book.getId());

            int rows = ps.executeUpdate();

            if (rows > 0)

                System.out.println("Book Updated Successfully!");

            else

                System.out.println("Book Not Found.");

        } catch (SQLException e) {

            e.printStackTrace();

        }
    }

    // ==========================
    // Delete Book
    // ==========================
    public void deleteBook(int id) {

        String sql = "DELETE FROM books WHERE id=?";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)

                System.out.println("Book Deleted Successfully!");

            else

                System.out.println("Book Not Found.");

        } catch (SQLException e) {

            e.printStackTrace();

        }
    }

    // ==========================
    // Check Availability
    // ==========================
    public boolean isBookAvailable(int id) {

        String sql = "SELECT available FROM books WHERE id=?";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return rs.getBoolean("available");
            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return false;
    }

    // ==========================
    // Update Availability
    // ==========================
    public void updateAvailability(int id, boolean status) {

        String sql = "UPDATE books SET available=? WHERE id=?";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setBoolean(1, status);

            ps.setInt(2, id);

            ps.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();

        }
    }

    // ==========================
    // Get All Books
    // ==========================
    public List<Book> getAllBooks() {

        List<Book> list = new ArrayList<>();

        String sql = "SELECT * FROM books";

        try {

            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {

                Book book = new Book();

                book.setId(rs.getInt("id"));
                book.setTitle(rs.getString("title"));
                book.setAuthor(rs.getString("author"));
                book.setAvailable(rs.getBoolean("available"));

                list.add(book);
            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return list;
    }
}