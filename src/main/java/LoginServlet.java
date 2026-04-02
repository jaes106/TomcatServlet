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

        boolean lengthCheck = pass != null && pass.length() >= 8;
        boolean upperCheck = pass != null && pass.matches(".*[A-Z].*");
        boolean digitCheck = pass != null && pass.matches(".*\\d.*");
        int specialCount = 0;
        if (pass != null) {
            for (char c : pass.toCharArray()) {
                if (!Character.isLetterOrDigit(c)) {
                    specialCount++;
                }
            }
        }
        boolean specialCheck = specialCount == 1;

        if (!(lengthCheck && upperCheck && digitCheck && specialCheck)) {
            out.println("<h3>Invalid Password</h3>");
            out.println("<p>Password must:</p>");
            out.println("<ul>");
            out.println("<li>Be at least 8 characters</li>");
            out.println("<li>Contain at least one uppercase letter</li>");
            out.println("<li>Contain at least one digit</li>");
            out.println("<li>Contain exactly one special character</li>");
            out.println("</ul>");
            return;
        }

        if ("Admin".equals(user) && "Jaes@123".equals(pass)) {
            RequestDispatcher rd = request.getRequestDispatcher("LoginSuccess.jsp");
            rd.forward(request, response);
        } else {
            out.println("<h3>Invalid Credentials</h3>");
        }
    }
}

