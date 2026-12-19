
package com.alumni;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        String username = null;
        int count = 0;

        // Read all cookies
        Cookie[] cookies = request.getCookies();

        if (cookies != null) {

            for (Cookie c : cookies) {

                if (c.getName().equals("username")) {
                    username = c.getValue();
                }

                if (c.getName().equals("visits")) {
                    try {
                        count = Integer.parseInt(c.getValue());
                    } catch (NumberFormatException e) {
                        count = 0;
                    }
                }
            }
        }

        out.println("<html><head><title>Alumni Welcome</title>");
        out.println("<style>");
        out.println("body{font-family:Arial;background:#eef2f7;}");
        out.println(".box{width:450px;margin:50px auto;background:white;padding:25px;border-radius:10px;}");
        out.println("h2{color:#234e70;}");
        out.println("</style></head><body>");

        out.println("<div class='box'>");

        if (username == null) {

            out.println("<h2>Hello, Guest!</h2>");
            out.println("<a href='name.html'>Enter Username</a>");

        } else {

            // Increase visit count
            count++;

            // Update visits cookie
            Cookie visitCookie = new Cookie("visits",
                    String.valueOf(count));

            visitCookie.setPath(request.getContextPath());

            response.addCookie(visitCookie);

            out.println("<h2>Welcome back, "
                    + username + "!</h2>");

            out.println("<p>You have visited this page "
                    + count + " times.</p>");
        }

        out.println("<hr>");
        out.println("Register Number: 37<br>");
        out.println("Server Time: " + new Date());

        out.println("</div></body></html>");
    }
}
