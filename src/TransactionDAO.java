package LibraryManagementSystem.src;

import java.sql.*;

public class TransactionDAO {

    private Connection conn;
    private BookDAO bookDAO;
    private UserDAO userDAO;

    public TransactionDAO() {

        conn = DBConnection.getConnection();
        bookDAO = new BookDAO();
        userDAO = new UserDAO();
    }

    // =====================================
    // Borrow Book
    // =====================================
    public void borrowBook(int bookId, int userId) {

        if (!bookDAO.isBookAvailable(bookId)) {

            System.out.println("Book is already borrowed.");
            return;
        }

        if (!userDAO.userExists(userId)) {

            System.out.println("User not found.");
            return;
        }

        String sql =
                "INSERT INTO transactions(book_id,user_id,issue_date) VALUES(?,?,?)";

        try {

            conn.setAutoCommit(false);

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, bookId);
            ps.setInt(2, userId);
            ps.setDate(3, new java.sql.Date(System.currentTimeMillis()));

            ps.executeUpdate();

            bookDAO.updateAvailability(bookId, false);

            conn.commit();

            System.out.println("\nBook Borrowed Successfully.");

        } catch (SQLException e) {

            try {

                conn.rollback();

            } catch (SQLException ex) {

                ex.printStackTrace();
            }

            e.printStackTrace();

        } finally {

            try {

                conn.setAutoCommit(true);

            } catch (SQLException e) {

                e.printStackTrace();
            }
        }
    }

    // =====================================
    // Return Book
    // =====================================
    public void returnBook(int bookId) {

        String sql =
                "UPDATE transactions SET return_date=? WHERE book_id=? AND return_date IS NULL";

        try {

            conn.setAutoCommit(false);

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setDate(1,
                    new java.sql.Date(System.currentTimeMillis()));

            ps.setInt(2, bookId);

            int rows = ps.executeUpdate();

            if (rows == 0) {

                System.out.println("Book is not currently borrowed.");

                conn.rollback();

                return;
            }

            bookDAO.updateAvailability(bookId, true);

            conn.commit();

            System.out.println("\nBook Returned Successfully.");

        } catch (SQLException e) {

            try {

                conn.rollback();

            } catch (SQLException ex) {

                ex.printStackTrace();
            }

            e.printStackTrace();

        } finally {

            try {

                conn.setAutoCommit(true);

            } catch (SQLException e) {

                e.printStackTrace();
            }
        }
    }

    // =====================================
    // View Transactions
    // =====================================
    public void viewTransactions() {

        String sql =
                "SELECT t.id, b.title, u.name, t.issue_date, t.return_date " +
                "FROM transactions t " +
                "JOIN books b ON t.book_id=b.id " +
                "JOIN users u ON t.user_id=u.id";

        try {

            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("\n========= TRANSACTION HISTORY =========");

            while (rs.next()) {

                System.out.println("---------------------------------------");

                System.out.println("Transaction ID : " + rs.getInt("id"));

                System.out.println("Book           : "
                        + rs.getString("title"));

                System.out.println("Borrowed By    : "
                        + rs.getString("name"));

                System.out.println("Issue Date     : "
                        + rs.getDate("issue_date"));

                System.out.println("Return Date    : "
                        + rs.getDate("return_date"));
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }

    // =====================================
    // Check if Book is Borrowed
    // =====================================
    public boolean isBorrowed(int bookId) {

        String sql =
                "SELECT * FROM transactions WHERE book_id=? AND return_date IS NULL";

        try {

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, bookId);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return false;
    }

    // =====================================
    // Delete Transaction
    // =====================================
    public void deleteTransaction(int transactionId) {

        String sql =
                "DELETE FROM transactions WHERE id=?";

        try {

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, transactionId);

            int rows = ps.executeUpdate();

            if (rows > 0)

                System.out.println("Transaction Deleted Successfully.");

            else

                System.out.println("Transaction Not Found.");

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }
}
