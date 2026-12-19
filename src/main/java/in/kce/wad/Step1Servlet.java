package in.kce.wad;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/Step1Servlet")
public class Step1Servlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        
        String name = request.getParameter("name");
        String from = request.getParameter("from");
        String to = request.getParameter("to");
        String date = request.getParameter("date");
        String passengers = request.getParameter("passengers");
        String busType = request.getParameter("busType");

        if (from.equals(to)) {
            response.getWriter().println(
                "<h2>Starting point and destination cannot be the same!</h2>");
            return;
        }

        HttpSession session = request.getSession();

        session.setAttribute("name", name);
        session.setAttribute("from", from);
        session.setAttribute("to", to);
        session.setAttribute("date", date);
        session.setAttribute("passengers", passengers);
        session.setAttribute("busType", busType);

        response.getWriter().println("<html><body>");

        response.getWriter().println("<h1 align='center'>AVAILABLE BUSES</h1>");

        response.getWriter().println("<hr>");

        response.getWriter().println("<h3>Passenger Details</h3>");
        response.getWriter().println("Name: " + name + "<br>");
        response.getWriter().println("From: " + from + "<br>");
        response.getWriter().println("To: " + to + "<br>");
        response.getWriter().println("Journey Date: " + date + "<br>");
        response.getWriter().println("Passengers: " + passengers + "<br>");
        response.getWriter().println("Bus Type: " + busType + "<br>");

        response.getWriter().println("<hr>");
        response.getWriter().println("<h3>Available Buses</h3>");

        response.getWriter().println("<table border='1' cellpadding='10'>");
        response.getWriter().println(
            "<tr><th>Bus Number</th><th>Bus Type</th><th>Departure</th><th>Fare</th></tr>");

        response.getWriter().println(
            "<tr><td>TN01AB1234</td><td>" + busType +
            "</td><td>08:00 AM</td><td>500</td></tr>");

        response.getWriter().println(
            "<tr><td>TN02CD5678</td><td>" + busType +
            "</td><td>10:00 AM</td><td>600</td></tr>");

        response.getWriter().println(
            "<tr><td>TN03EF9012</td><td>" + busType +
            "</td><td>06:00 PM</td><td>700</td></tr>");

        response.getWriter().println("</table>");

        response.getWriter().println("<hr>");
        response.getWriter().println("<center>");
        response.getWriter().println("<p>Register Number: 25ITDA63</p>");
        response.getWriter().println("</center>");

        response.getWriter().println("</body></html>");
    }
}