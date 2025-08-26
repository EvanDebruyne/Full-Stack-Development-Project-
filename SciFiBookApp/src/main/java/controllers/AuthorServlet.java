package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.RequestDispatcher;

import java.io.IOException;
import java.util.ArrayList;

import DBhelpers.BookDBHelper;
import model.Book;

@WebServlet("/author")
public class AuthorServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String author = request.getParameter("name");

        BookDBHelper bdb = new BookDBHelper();
        ArrayList<Book> books = bdb.getBooksByAuthor(author);

        request.setAttribute("bookList", books);
        request.setAttribute("authorFilter", author);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/authorView.jsp");
        dispatcher.forward(request, response);
    }
}
