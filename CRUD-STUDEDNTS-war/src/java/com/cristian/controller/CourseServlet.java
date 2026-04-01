/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.cristian.controller;

import com.cristian.entity.Course;
import com.cristian.entity.Student;
import com.cristian.session.CourseFacadeLocal;
import com.cristian.session.StudentFacadeLocal;
import jakarta.ejb.EJB;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author cristian-cortes
 */
@WebServlet(name = "CourseServlet", urlPatterns = {"/CourseServlet"})
public class CourseServlet extends HttpServlet {

    @EJB
    private StudentFacadeLocal studentFacade;

    @EJB
    private CourseFacadeLocal courseFacade;

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String courseidStr = request.getParameter("courseid");
        int courseid = courseidStr != null && !courseidStr.equals("") ? Integer.parseInt(courseidStr) : 0;
        String coursename = request.getParameter("coursename");
        String creditsStr = request.getParameter("credits");
        int credits = creditsStr != null && !creditsStr.equals("") ? Integer.parseInt(creditsStr) : 0;

        String semesterStr = request.getParameter("semester");
        int semester = semesterStr != null && !semesterStr.equals("") ? Integer.parseInt(semesterStr) : 0;

        String maxStudentsStr = request.getParameter("maxstudents");
        int maxstudents = maxStudentsStr != null && !maxStudentsStr.equals("") ? Integer.parseInt(maxStudentsStr) : 0;

        Course course = new Course(courseid, coursename, credits, semester, maxstudents);

        String[] studentids = request.getParameterValues("students");

        List<Student> students = new ArrayList<>();

        if (studentids != null) {
            for (String id : studentids) {
                Student s = studentFacade.find(Integer.parseInt(id));
                students.add(s);
            }
        }

        course.setStudentList(students);

        if ("Add".equalsIgnoreCase(action)) {
            courseFacade.create(course);
        } else if ("Edit".equalsIgnoreCase(action)) {
            courseFacade.edit(course);
        } else if ("Delete".equalsIgnoreCase(action)) {
            courseFacade.delete(courseid);
        } else if ("Search".equalsIgnoreCase(action)) {
            course = courseFacade.find(courseid);
        }

        request.setAttribute("course", course);
        request.setAttribute("allCourses", courseFacade.findAll());
        request.setAttribute("allStudents", studentFacade.findAll());
        request.getRequestDispatcher("courses.jsp").forward(request, response);
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("allCourses", courseFacade.findAll());
        request.setAttribute("allStudents", studentFacade.findAll());

        request.getRequestDispatcher("courses.jsp").forward(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
