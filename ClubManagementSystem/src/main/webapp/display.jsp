<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    String sessionStudentId = (String) session.getAttribute("studentId");
    if (sessionStudentId == null) {
        response.sendRedirect("Login.jsp");
        return;
    }
    String studentId = (String) request.getAttribute("studentId");
    if (studentId == null) {
        studentId = sessionStudentId;
    }
    String name = (String) request.getAttribute("name");
    String ic = (String) request.getAttribute("ic");
    String email = (String) request.getAttribute("email");
    String contNum = (String) request.getAttribute("cont_num");
    String faculty = (String) request.getAttribute("faculty");
    String program = (String) request.getAttribute("program");
    String year = (String) request.getAttribute("year");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Profile</title>
<link rel="stylesheet" href="table.css">
<link rel="icon" type="image/x-icon" href="https://cdn-b.heylink.me/media/users/og_image/a1adb54527104a50ac887d6a299ee511.webp">
</head>
<body>
<script id="replace_with_navbar" src="nav.js"></script>
<div class="table-wrapper" style="max-width:800px; margin: 80px auto;">
    <h2 style="text-align:center; margin-bottom: 20px;">My Profile</h2>
    <table>
        <tbody>
            <tr><th>Student ID</th><td><%= studentId %></td></tr>
            <tr><th>Name</th><td><%= name != null ? name : "-" %></td></tr>
            <tr><th>IC Number</th><td><%= ic != null ? ic : "-" %></td></tr>
            <tr><th>Email</th><td><%= email != null ? email : "-" %></td></tr>
            <tr><th>Contact Number</th><td><%= contNum != null ? contNum : "-" %></td></tr>
            <tr><th>Faculty</th><td><%= faculty != null ? faculty : "-" %></td></tr>
            <tr><th>Program</th><td><%= program != null ? program : "-" %></td></tr>
            <tr><th>Year of Study</th><td><%= year != null ? year : "-" %></td></tr>
        </tbody>
    </table>
    <div style="text-align:center; margin-top:24px;">
        <a href="UpdateServlet" class="btn" style="text-decoration:none;display:inline-block;padding:10px 20px;background:#4CAF50;color:#fff;border-radius:8px;margin-right:10px;">Edit Profile</a>
        <a href="welcome.jsp" class="btn" style="text-decoration:none;display:inline-block;padding:10px 20px;background:#03A9F4;color:#fff;border-radius:8px;">Back to Home</a>
    </div>
</div>
</body>
</html>
