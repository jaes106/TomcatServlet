import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.*;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException, ServletException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String user = request.getParameter("username");
        String pass = request.getParameter("password");

        boolean isValidName = user != null && user.matches("^[A-Z][a-zA-Z]{2,}$");

        if (!isValidName) {
            out.println("<h3>Invalid Name</h3>");
            out.println("<p>Name must start with a capital letter and be at least 3 characters long.</p>");
            return;
        }

        if ("Admin".equals(user) && "1234".equals(pass)) {
            RequestDispatcher rd = request.getRequestDispatcher("LoginSuccess.jsp");
            rd.forward(request, response);
        } else {
            out.println("<h3>Invalid Credentials</h3>");
        }
    }
}

