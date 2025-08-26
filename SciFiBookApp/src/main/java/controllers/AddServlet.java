package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.RequestDispatcher;

import java.io.IOException;

import model.Book;
import DBhelpers.BookDBHelper;

@WebServlet("/add")
public class AddServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String title = request.getParameter("title");
        String author = request.getParameter("author");
        int pages = Integer.parseInt(request.getParameter("pages"));

        
        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setPages(pages);

        BookDBHelper bdb = new BookDBHelper();
        bdb.doAdd(book);

        response.sendRedirect("read");
    }
}



