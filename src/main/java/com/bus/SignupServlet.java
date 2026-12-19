package com.bus;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        response.setCharacterEncoding("UTF-8");

        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        out.println("<html><body>");

        if (!password.equals(confirmPassword)) {
            out.println("<h2>Passwords do not match!</h2>");
            out.println("<a href='signup.html'>Try Again</a>");
        } else {

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");

                Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/busdb",
                        "root",
                        "12345"
                );

                String sql = "INSERT INTO users (name, email, username, password) VALUES (?, ?, ?, ?)";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, username);
                ps.setString(4, password);

                int result = ps.executeUpdate();

                if (result > 0) {
                    out.println("<h2>Signup Successful!</h2>");
                    out.println("<p>Your account has been created.</p>");
                    out.println("<a href='login.html'>Login Here</a>");
                } else {
                    out.println("<h2>Signup Failed!</h2>");
                }

                ps.close();
                con.close();

            } catch (Exception e) {
                out.println("<h2>Signup Error!</h2>");
                out.println("<p>" + e.getMessage() + "</p>");
                out.println("<a href='signup.html'>Try Again</a>");
            }
        }

        out.println("<hr>");
        out.println("<center>");
        out.println("<p>Register Number: 25ITDA63</p>");
        out.println("</center>");
        out.println("</body></html>");
    }
}