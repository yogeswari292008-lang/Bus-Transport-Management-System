package in.kce.wad;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Getting passenger details
        String name = request.getParameter("name");
        String age = request.getParameter("age");
        String gender = request.getParameter("gender");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");
        String address = request.getParameter("address");

        // Checking empty values
        if (name == null || name.isEmpty())
            name = "Not specified";

        if (age == null || age.isEmpty())
            age = "Not specified";

        if (gender == null || gender.isEmpty())
            gender = "Not specified";

        if (phone == null || phone.isEmpty())
            phone = "Not specified";

        if (email == null || email.isEmpty())
            email = "Not specified";

        if (address == null || address.isEmpty())
            address = "Not specified";

        // Displaying output
        out.println("<html>");
        out.println("<head><title>Passenger Registration Details</title></head>");
        out.println("<body>");

        out.println("<h1 align='center'>BUS TRANSPORT MANAGEMENT SYSTEM</h1>");
        out.println("<hr>");

        out.println("<h2 align='center'>Passenger Registration Details</h2>");

        out.println("<center>");
        out.println("<table border='1' cellpadding='10'>");

        out.println("<tr><th>Field</th><th>Value</th></tr>");

        out.println("<tr><td>Passenger Name</td><td>" + name + "</td></tr>");
        out.println("<tr><td>Age</td><td>" + age + "</td></tr>");
        out.println("<tr><td>Gender</td><td>" + gender + "</td></tr>");
        out.println("<tr><td>Phone Number</td><td>" + phone + "</td></tr>");
        out.println("<tr><td>Email</td><td>" + email + "</td></tr>");
        out.println("<tr><td>Address</td><td>" + address + "</td></tr>");

        out.println("</table>");
        out.println("</center>");

        // Footer
        out.println("<hr>");
        out.println("<center>");
        out.println("<p>Register Number: 25ITDA63</p>");
        out.println("<p>Server Time: " + new Date() + "</p>");
        out.println("</center>");

        out.println("</body>");
        out.println("</html>");
    }
}