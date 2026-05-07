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

public class DisplayServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("studentId") == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        String studentId = (String) session.getAttribute("studentId");
        if (studentId != null) studentId = studentId.trim();

        try (Connection con = DBUtil.getConnection();
                PreparedStatement pst = con.prepareStatement(
                        "SELECT `student_id`, `name`, `ic`, `email`, `cont_num`, `faculty`, `program`, `year` FROM student WHERE student_id = ?")) {
            pst.setString(1, studentId);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    request.setAttribute("studentId", rs.getString("student_id"));
                    request.setAttribute("name", rs.getString("name"));
                    request.setAttribute("ic", rs.getString("ic"));
                    request.setAttribute("email", rs.getString("email"));
                    request.setAttribute("cont_num", rs.getString("cont_num"));
                    request.setAttribute("faculty", rs.getString("faculty"));
                    request.setAttribute("program", rs.getString("program"));
                    request.setAttribute("year", rs.getString("year"));
                    request.getRequestDispatcher("display.jsp").forward(request, response);
                    return;
                }
            }

            session.invalidate();
            response.sendRedirect("Login.jsp");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Unable to load your profile. Please log in again.");
            request.getRequestDispatcher("Login.jsp").forward(request, response);
        }
    }
}
