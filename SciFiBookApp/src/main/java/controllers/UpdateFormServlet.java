package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.RequestDispatcher;

import java.io.IOException;

import DBhelpers.BookDBHelper;
import model.Book;

@WebServlet("/update")
public class UpdateFormServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int bookID = Integer.parseInt(request.getParameter("bookID"));
        BookDBHelper bdb = new BookDBHelper();
        Book book = bdb.getBookByID(bookID);

        request.setAttribute("book", book);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/updateform.jsp");
        dispatcher.forward(request, response);
    }
}
