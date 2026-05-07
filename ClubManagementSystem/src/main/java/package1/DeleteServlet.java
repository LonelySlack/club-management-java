package package1;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class DeleteServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect("delete.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("studentId") == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        String studentId = (String) session.getAttribute("studentId");
        if (studentId != null) studentId = studentId.trim();

        try (Connection con = DBUtil.getConnection();
                PreparedStatement pst = con.prepareStatement("DELETE FROM student WHERE student_id = ?")) {
            pst.setString(1, studentId);
            int deleted = pst.executeUpdate();

            if (deleted == 1) {
                session.invalidate();
                response.sendRedirect("Login.jsp?message=Account+deleted+successfully");
                return;
            }

            request.setAttribute("error", "Unable to delete your account. Please try again.");
            request.getRequestDispatcher("delete.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Internal error while deleting your account.");
            request.getRequestDispatcher("delete.jsp").forward(request, response);
        }
    }
}
