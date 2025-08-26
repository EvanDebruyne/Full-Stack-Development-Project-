package DBhelpers;

import java.io.UnsupportedEncodingException;
import java.sql.*;
import model.Book;
import java.util.ArrayList;
import java.util.ArrayList;
import java.util.ArrayList;

public class BookDBHelper {
    private Connection connection;

    public BookDBHelper() {
        connection = MyDBConnection.getConnection();
    }

    public ResultSet doReadAll() {
        String query = "SELECT bookID, title, author, pages FROM books";
        ResultSet results = null;
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            results = ps.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return results;
    }

    public String getHTMLTable(ResultSet results) {
        StringBuilder table = new StringBuilder();
        table.append("<table border='1'>");
        table.append("<tr><th>Title</th><th>Author</th><th>Pages</th><th>Actions</th></tr>");

        try {
            while (results.next()) {
                Book book = new Book(
                    results.getInt("bookID"),
                    results.getString("title"),
                    results.getString("author"),
                    results.getInt("pages")
                );

                table.append("<tr>");
                table.append("<td>" + book.getTitle() + "</td>");
                
                table.append("<td>");
                try {
					table.append("<a href='author?name=" + java.net.URLEncoder.encode(book.getAuthor(), "UTF-8") + "'>");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
                table.append(book.getAuthor());
                table.append("</a>");
                table.append("</td>");

                table.append("<td>" + book.getPages() + "</td>");
                table.append("<td>");
                table.append("<form action='update' method='post'>");
                table.append("<input type='hidden' name='bookID' value='" + book.getBookID() + "'>");
                table.append("<input type='submit' value='Update'>");
                table.append("</form>");
                table.append("<form action='delete' method='post'>");
                table.append("<input type='hidden' name='bookID' value='" + book.getBookID() + "'>");
                table.append("<input type='submit' value='Delete'>");
                table.append("</form>");
                table.append("</td>");
                table.append("</tr>");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        table.append("</table>");
        return table.toString();
    }
    
 


    public void doAdd(Book book) {
        String query = "INSERT INTO books (title, author, pages) VALUES (?, ?, ?)";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getPages());
            ps.executeUpdate();
            System.out.println("✅ Book inserted.");
        } catch (SQLException e) {
            System.out.println("❌ SQL ERROR on insert.");
            e.printStackTrace();
        }
    }

    public void doDelete(int bookID) {
        String query = "DELETE FROM books WHERE bookID = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, bookID);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public Book getBookByID(int bookID) {
        String query = "SELECT * FROM books WHERE bookID = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, bookID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Book(
                    rs.getInt("bookID"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getInt("pages")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    public void updateBook(Book book) {
        String query = "UPDATE books SET title = ?, author = ?, pages = ? WHERE bookID = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getPages());
            ps.setInt(4, book.getBookID());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
   
    public ArrayList<Book> getBooksByAuthor(String authorName) {
        ArrayList<Book> books = new ArrayList<>();
        String query = "SELECT * FROM books WHERE author = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, authorName);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Book book = new Book(
                    rs.getInt("bookID"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getInt("pages")
                );
                books.add(book);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return books;
    }

    
    
}
