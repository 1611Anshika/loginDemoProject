package com.demo;

import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String u = req.getParameter("username");
        String p = req.getParameter("password");

        if ("admin".equals(u) && "1234".equals(p)) {
            HttpSession s = req.getSession();
            s.setAttribute("username", u);

            RequestDispatcher rd = req.getRequestDispatcher("welcome.jsp");
            rd.forward(req, res);
        } else {
            req.setAttribute("error", "Invalid username or password");
            RequestDispatcher rd = req.getRequestDispatcher("login.jsp");
            rd.forward(req, res);
        }
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.sendRedirect("login.jsp");
    }
}
