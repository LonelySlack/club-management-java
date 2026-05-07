package package1;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class LoginServlet extends HttpServlet {
private static final long serialVersionUID = 1L;

@Override
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
request.setCharacterEncoding("UTF-8");
String sid = request.getParameter("student_id");
if (sid != null) sid = sid.trim();
String password = request.getParameter("password");

if (sid == null || sid.isBlank() || password == null || password.isBlank()) {
request.setAttribute("error", "Student ID and password are required.");
request.getRequestDispatcher("Login.jsp").forward(request, response);
return;
}

String hashedPassword = DBUtil.hashPassword(password);

try (Connection con = DBUtil.getConnection();
PreparedStatement pst = con.prepareStatement("SELECT * FROM student WHERE student_id = ? AND password = ?")) {

pst.setString(1, sid);
pst.setString(2, hashedPassword);

try (ResultSet rs = pst.executeQuery()) {
if (rs.next()) {
HttpSession session = request.getSession();
session.setAttribute("studentId", sid);
session.setAttribute("studentName", rs.getString("name"));
response.sendRedirect("welcome.jsp");
return;
}

request.setAttribute("error", "Invalid Student ID or Password. Please try again.");
request.getRequestDispatcher("Login.jsp").forward(request, response);
}
} catch (Exception e) {
e.printStackTrace();
request.setAttribute("error", "Login failed due to an internal error. Please try again later.");
request.getRequestDispatcher("Login.jsp").forward(request, response);
}
}
}
