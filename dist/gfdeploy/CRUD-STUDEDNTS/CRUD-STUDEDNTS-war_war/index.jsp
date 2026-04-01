<%-- 
    Document   : studentinfo
    Created on : Mar 31, 2026, 8:24:51 PM
    Author     : cristian-cortes
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="style.css">
        <title>Student Information</title>
    </head>
    <body>
        <h1>Student Information</h1>
        <form action="./StudentServlet" method="POST">
            <table>
                <tr>
                    <td>Student Id</td>
                    <td><input type="text" name="studentid" value="${student.studentid}" /></td>
                </tr>
                <tr>
                    <td>First Name</td>
                    <td><input type="text" name="firstname" value="${student.firstname}" /></td>
                </tr>
                <tr>
                    <td>Last Name</td>
                    <td><input type="text" name="lastname" value="${student.lastname}" /></td>
                </tr>
                <tr>
                    <td>Year Level</td>
                    <td><input type="text" name="yearlevel" value="${student.yearlevel}" /></td>
                </tr>
                <tr>
                    <td>Courses</td>
                    <td><select name="courses" multiple>
                            <c:forEach items="${allCourses}" var="c">
                                <option value="${c.courseid}">${c.coursename}</option>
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
            <tr>
                <th>ID</th>
                <th>First Name</th>
                <th>Last Name</th>
                <th>Year Level</th>
                <th>Courses</th>
            </tr>
            <c:forEach items="${allStudents}" var="s">
                <tr>
                    <td>${s.studentid}</td>
                    <td>${s.firstname}</td>
                    <td>${s.lastname}</td>
                    <td>${s.yearlevel}</td>
                    <td>
                        <c:forEach items="${s.courseList}" var="c">
                            ${c.coursename} <br>
                        </c:forEach>
                    </td>
                </tr>
            </c:forEach> 
        </table>
        <br>
        <a href="./CourseServlet">Course Information</a>
    </body>
</html>
