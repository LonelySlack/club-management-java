package package1;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class SignupServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String studentId = request.getParameter("student_id");
        if (studentId != null) studentId = studentId.trim();
        String name = request.getParameter("name");
        String ic = request.getParameter("ic");
        String email = request.getParameter("email");
        String contNum = request.getParameter("cont_num");
        String faculty = request.getParameter("faculty");
        String program = request.getParameter("program");
        String year = request.getParameter("year");
        String password = request.getParameter("password");

        if (studentId == null || studentId.isBlank() || name == null || name.isBlank() || ic == null || ic.isBlank()
                || email == null || email.isBlank() || contNum == null || contNum.isBlank() || faculty == null
                || faculty.isBlank() || program == null || program.isBlank() || year == null || year.isBlank()
                || password == null || password.isBlank()) {
            request.setAttribute("error", "All fields are required for sign up.");
            request.getRequestDispatcher("Signup.jsp").forward(request, response);
            return;
        }

        String hashedPassword = DBUtil.hashPassword(password);

        try (Connection con = DBUtil.getConnection();
                PreparedStatement checkStmt = con.prepareStatement("SELECT student_id FROM student WHERE student_id = ?")) {
            checkStmt.setString(1, studentId);

            try (ResultSet rs = checkStmt.executeQuery()) {
                if (rs.next()) {
                    request.setAttribute("error", "A user with this Student ID already exists.");
                    request.getRequestDispatcher("Signup.jsp").forward(request, response);
                    return;
                }
            }

            try (PreparedStatement insertStmt = con.prepareStatement(
                    "INSERT INTO student(`student_id`, `name`, `ic`, `email`, `cont_num`, `faculty`, `program`, `year`, `password`) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)") ) {
                insertStmt.setString(1, studentId);
                insertStmt.setString(2, name);
                insertStmt.setString(3, ic);
                insertStmt.setString(4, email);
                insertStmt.setString(5, contNum);
                insertStmt.setString(6, faculty);
                insertStmt.setString(7, program);
                insertStmt.setString(8, year);
                insertStmt.setString(9, hashedPassword);

                int inserted = insertStmt.executeUpdate();
                if (inserted == 1) {
                    request.setAttribute("message", "Account created successfully. Please log in.");
                    request.getRequestDispatcher("Login.jsp").forward(request, response);
                    return;
                }
            }

            request.setAttribute("error", "Unable to create your account. Please try again.");
            request.getRequestDispatcher("Signup.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "An internal error occurred while creating your account.");
            request.getRequestDispatcher("Signup.jsp").forward(request, response);
        }
    }
}
