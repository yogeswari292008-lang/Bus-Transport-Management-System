package com.bus;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/VisitServlet")
public class VisitServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int count = 1;

        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            for (Cookie c : cookies) {
                if (c.getName().equals("visitCount")) {
                    try {
                        count = Integer.parseInt(c.getValue()) + 1;
                    } catch (NumberFormatException e) {
                        count = 1;
                    }
                }
            }
        }

        Cookie visitCookie = new Cookie("visitCount",
                                        String.valueOf(count));
        visitCookie.setMaxAge(60 * 60 * 24 * 30);
        response.addCookie(visitCookie);

        out.println("<html><body>");
        out.println("<h2>Bus Transport Visit Counter</h2>");
        out.println("<h3>Your visit count: " + count + "</h3>");
        out.println("<p>Server Time: " + new Date() + "</p>");
        out.println("<hr>");
        
        out.println("<center>");
        out.println("<p>Register Number: 25ITDA63</p>");
        out.println("</center>");
    }
}