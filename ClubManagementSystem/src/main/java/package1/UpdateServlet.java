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

public class UpdateServlet extends HttpServlet {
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
                        "SELECT * FROM student WHERE student_id = ?")) {
            pst.setString(1, studentId);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    request.setAttribute("student_id", rs.getString("student_id"));
                    request.setAttribute("name", rs.getString("name"));
                    request.setAttribute("ic", rs.getString("ic"));
                    request.setAttribute("email", rs.getString("email"));
                    request.setAttribute("cont_num", rs.getString("cont_num"));
                    request.setAttribute("faculty", rs.getString("faculty"));
                    request.setAttribute("program", rs.getString("program"));
                    request.setAttribute("year", rs.getString("year"));
                    request.getRequestDispatcher("UpdateProfile.jsp").forward(request, response);
                } else {
                    response.sendRedirect("welcome.jsp");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("welcome.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("studentId") == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        request.setCharacterEncoding("UTF-8");
        String studentId = (String) session.getAttribute("studentId");
        if (studentId != null) studentId = studentId.trim();
        
        String name = request.getParameter("name");
        String ic = request.getParameter("ic");
        String email = request.getParameter("email");
        String contNum = request.getParameter("cont_num");
        String faculty = request.getParameter("faculty");
        String program = request.getParameter("program");
        String year = request.getParameter("year");

        try (Connection con = DBUtil.getConnection();
                PreparedStatement pst = con.prepareStatement(
                        "UPDATE student SET `name`=?, `ic`=?, `email`=?, `cont_num`=?, `faculty`=?, `program`=?, `year`=? WHERE `student_id`=?")) {
            pst.setString(1, name);
            pst.setString(2, ic);
            pst.setString(3, email);
            pst.setString(4, contNum);
            pst.setString(5, faculty);
            pst.setString(6, program);
            pst.setString(7, year);
            pst.setString(8, studentId);

            int updated = pst.executeUpdate();
            System.out.println("Update Profile - Student ID: " + studentId + ", Rows updated: " + updated);
            
            if (updated > 0) {
                session.setAttribute("studentName", name);
                response.sendRedirect("DisplayServlet");
            } else {
                request.setAttribute("error", "No profile found to update.");
                request.setAttribute("student_id", studentId);
                request.setAttribute("name", name);
                request.setAttribute("ic", ic);
                request.setAttribute("email", email);
                request.setAttribute("cont_num", contNum);
                request.setAttribute("faculty", faculty);
                request.setAttribute("program", program);
                request.setAttribute("year", year);
                request.getRequestDispatcher("UpdateProfile.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "An error occurred: " + e.getMessage());
            request.setAttribute("student_id", studentId);
            request.setAttribute("name", name);
            request.setAttribute("ic", ic);
            request.setAttribute("email", email);
            request.setAttribute("cont_num", contNum);
            request.setAttribute("faculty", faculty);
            request.setAttribute("program", program);
            request.setAttribute("year", year);
            request.getRequestDispatcher("UpdateProfile.jsp").forward(request, response);
        }
    }
}
