<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<%@ page import="package1.DBUtil" %>
<%
    String sessionStudentId = (String) session.getAttribute("studentId");
    if (sessionStudentId == null) {
        response.sendRedirect("Login.jsp");
        return;
    }

    String error = null;
    String message = request.getParameter("message");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>All Students</title>
    <link rel="stylesheet" href="table.css">
    <link rel="icon" type="image/x-icon" href="https://cdn-b.heylink.me/media/users/og_image/a1adb54527104a50ac887d6a299ee511.webp">
</head>
<body>
<script id="replace_with_navbar" src="nav.js"></script>
<div class="table-wrapper">
    <h2 style="text-align: center; margin-bottom: 20px;">All Students</h2>

    <% if (error != null) { %>
        <div style="margin-bottom:16px;padding:12px;background:#f8d7da;color:#721c24;border:1px solid #f5c6cb;border-radius:8px;"><%= error %></div>
    <% } %>
    <% if (message != null) { %>
        <div style="margin-bottom:16px;padding:12px;background:#d4edda;color:#155724;border:1px solid #c3e6cb;border-radius:8px;"><%= message %></div>
    <% } %>

    <table>
        <thead>
            <tr>
                <th>Student ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Faculty</th>
            </tr>
        </thead>
        <tbody>
        <%
            try (Connection con = DBUtil.getConnection();
                 Statement stmt = con.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT student_id, name, email, faculty FROM student")) {

                boolean hasData = false;
                while (rs.next()) {
                    hasData = true;
        %>
            <tr>
                <td><%= rs.getString("student_id") %></td>
                <td><%= rs.getString("name") %></td>
                <td><%= rs.getString("email") %></td>
                <td><%= rs.getString("faculty") %></td>
            </tr>
        <%
                }
                if (!hasData) {
        %>
            <tr>
                <td colspan="4" style="text-align:center;">No students found.</td>
            </tr>
        <%
                }
            } catch (Exception e) {
                error = "Unable to load student data.";
        %>
            <tr>
                <td colspan="4" style="text-align:center;color:red;">Error loading data.</td>
            </tr>
        <%
            }
        %>
        </tbody>
    </table>

    <div style="text-align:center; margin-top:24px;">
        <a href="welcome.jsp" style="text-decoration:none;display:inline-block;padding:10px 20px;background:#03A9F4;color:#fff;border-radius:8px;">Back to Home</a>
    </div>
</div>
</body>
</html>
