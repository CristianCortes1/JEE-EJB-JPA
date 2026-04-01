<%-- 
    Document   : courses
    Created on : Apr 1, 2026, 12:13:18 AM
    Author     : cristian-cortes
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="style.css">
        <title>Course Information</title>
    </head>
    <body>
        <h1>Course Information</h1>
        <form action="./CourseServlet" method="POST">
            <table>
                <tr>
                    <td>Course Id</td>
                    <td><input type="text" name="courseid" value="${course.courseid}" /></td>
                </tr>
                <tr>
                    <td>Course Name</td>
                    <td><input type="text" name="coursename" value="${course.coursename}" /></td>
                </tr>
                <tr>
                    <td>Credits</td>
                    <td><input type="text" name="credits" value="${course.credits}" /></td>
                </tr>
                <tr>
                    <td>Semester</td>
                    <td><input type="text" name="semester" value="${course.semester}" /></td>
                </tr>
                <tr>
                    <td>Max Students</td>
                    <td><input type="text" name="maxstudents" value="${course.maxstudents}" /></td>
                </tr>
                <tr>
                    <td>Students</td>
                    <td><select name="students" multiple>
                            <c:forEach items="${allStudents}" var="s">
                                <option value="${s.studentid}">${s.firstname} ${s.lastname}</option>
                            </c:forEach>
                        </select></td>
                </tr>
                <tr>
                    <td colspan="2">
                        <input type="submit" name="action" value="Add" />
                        <input type="submit" name="action" value="Edit" />
                        <input type="submit" name="action" value="Delete" />
                        <input type="submit" name="action" value="Search" />
                    </td>
                </tr>
            </table>
        </form>
        <br>
        <table border="1">
            <th>ID</th>
            <th>Course Name</th>
            <th>Credits</th>
            <th>Semester</th>
            <th>Max Students</th>
            <th>Students</th>
                <c:forEach items="${allCourses}" var="c">
                <tr>
                    <td>${c.courseid}</td>
                    <td>${c.coursename}</td>
                    <td>${c.credits}</td>
                    <td>${c.semester}</td>
                    <td>${c.maxstudents}</td>
                    <td>
                        <c:forEach items="${c.studentList}" var="s">
                            ${s.firstname} ${s.lastname} 
                            <br>
                        </c:forEach>
                    </td>
                </tr>
            </c:forEach> 
        </table>
        <br>
        <a href="StudentServlet">Student Information</a>
    </body>
</html>
