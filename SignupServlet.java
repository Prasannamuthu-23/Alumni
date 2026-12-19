package com.alumni;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        User u = new User();

        u.setUsername(request.getParameter("username"));
        u.setPassword(request.getParameter("password"));
        u.setEmail(request.getParameter("email"));
        u.setBatch(request.getParameter("batch"));
        u.setCompany(request.getParameter("company"));
        u.setCity(request.getParameter("city"));
        u.setMentoring(request.getParameter("mentoring"));

        UserDAO dao = new UserDAO();

        String result = dao.register(u);

        out.println("<html><body style='font-family:Arial;text-align:center'>");

        if ("SUCCESS".equals(result)) {

            out.println("<h2 style='color:green'>Registration Successful!</h2>");
            out.println("<p>Your alumni account has been created.</p>");
            out.println("<a href='login.html'>Login Now</a>");

        } else {

            out.println("<h2 style='color:red'>" + escape(result) + "</h2>");
            out.println("<a href='signup.html'>Try Again</a>");
        }

        out.println("<hr>Register Number: 37");
        out.println("<br>Server Time: " + new java.util.Date());

        out.println("</body></html>");
    }

    private String escape(String s) {

        if (s == null) return "";

        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}