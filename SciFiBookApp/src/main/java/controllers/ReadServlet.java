package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.RequestDispatcher;

import java.io.IOException;
import java.sql.ResultSet;

import DBhelpers.BookDBHelper;

@WebServlet("/")
public class ReadServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        System.out.println("✅ ReadServlet triggered");
        doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            BookDBHelper bdb = new BookDBHelper();
            ResultSet results = bdb.doReadAll();
            String table = bdb.getHTMLTable(results);
            request.setAttribute("table", table);
            RequestDispatcher dispatcher = request.getRequestDispatcher("/read.jsp");
            dispatcher.forward(request, response);
        } catch (Exception e) {
            e.printStackTrace(response.getWriter());  // this will show the error in browser
        }
    }
}
