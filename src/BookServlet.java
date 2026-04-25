import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import java.util.*;

// MODULE 4 - Servlets
@WebServlet("/books")
public class BookServlet extends HttpServlet {

    private BookManager manager = new BookManager();

    // Handle GET request - Show all books
    @Override
    protected void doGet(HttpServletRequest request, 
                         HttpServletResponse response) 
                         throws ServletException, IOException {

        // MODULE 4 - Session Tracking
        HttpSession session = request.getSession();
        session.setAttribute("lastVisited", new Date().toString());

        // MODULE 4 - Cookies
        Cookie visitCookie = new Cookie("visitor", "library_user");
        visitCookie.setMaxAge(60 * 60 * 24); // 1 day
        response.addCookie(visitCookie);

        // Get all books using Collections (MODULE 1)
        List<Book> books = manager.getAllBooks();
        request.setAttribute("books", books);

        // Forward to JSP page
        RequestDispatcher rd = request.getRequestDispatcher("/books.jsp");
        rd.forward(request, response);
    }

    // Handle POST request - Add a book
    @Override
    protected void doPost(HttpServletRequest request, 
                          HttpServletResponse response) 
                          throws ServletException, IOException {

        // MODULE 2 - String Handling
        String title = request.getParameter("title").trim();
        String author = request.getParameter("author").trim();
        double price = Double.parseDouble(request.getParameter("price"));

        manager.addBook(title, author, price);

        // Redirect back to book list
        response.sendRedirect("books");
    }
}