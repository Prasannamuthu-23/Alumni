package com.alumni;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.annotation.WebServlet;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();

        if (dao.login(username, password)) {

            HttpSession session = request.getSession();

            session.setAttribute("username", username);

            response.sendRedirect("WelcomeServlet");

        } else {

            PrintWriter out = response.getWriter();

            out.println("<html><body style='font-family:Arial;text-align:center'>");

            out.println("<h2 style='color:red'>Invalid Username or Password!</h2>");

            out.println("<form action='LoginServlet' method='post'>");

            out.println("<input type='text' name='username' placeholder='Username' required><br><br>");

            out.println("<input type='password' name='password' placeholder='Password' required><br><br>");

            out.println("<button type='submit'>Login</button>");

            out.println("</form>");

            out.println("<a href='signup.html'>Create Account</a>");

            out.println("<hr>Register Number: 37");
            out.println("<br>Server Time: " + new java.util.Date());

            out.println("</body></html>");
        }
    }
}