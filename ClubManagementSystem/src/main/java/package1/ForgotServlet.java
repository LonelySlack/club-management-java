package package1;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ForgotServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String studentId = request.getParameter("student_id");
        if (studentId != null) studentId = studentId.trim();
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirm_password");

        if (studentId == null || studentId.isBlank() || password == null || password.isBlank()
                || confirmPassword == null || confirmPassword.isBlank()) {
            request.setAttribute("error", "Please provide student id and both password fields.");
            request.getRequestDispatcher("ResetPassword.jsp").forward(request, response);
            return;
        }

        if (!password.equals(confirmPassword)) {
            request.setAttribute("error", "Passwords do not match.");
            request.getRequestDispatcher("ResetPassword.jsp").forward(request, response);
            return;
        }

        String hashedPassword = DBUtil.hashPassword(password);

        try (Connection con = DBUtil.getConnection();
                PreparedStatement pst = con.prepareStatement("UPDATE student SET password = ? WHERE student_id = ?")) {
            pst.setString(1, hashedPassword);
            pst.setString(2, studentId);

            int updated = pst.executeUpdate();
            if (updated == 1) {
                request.setAttribute("message", "Password changed successfully. Please log in.");
                request.getRequestDispatcher("Login.jsp").forward(request, response);
                return;
            }

            request.setAttribute("error", "No account was found with that Student ID.");
            request.getRequestDispatcher("ResetPassword.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Unable to reset your password right now. Please try again later.");
            request.getRequestDispatcher("ResetPassword.jsp").forward(request, response);
        }
    }
}
