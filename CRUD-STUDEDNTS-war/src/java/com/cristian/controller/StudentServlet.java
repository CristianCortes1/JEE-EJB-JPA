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
@WebServlet(name = "StudentServlet", urlPatterns = {"/StudentServlet"})
public class StudentServlet extends HttpServlet {

    @EJB
    private CourseFacadeLocal courseFacade;

    @EJB
    private StudentFacadeLocal studentDao;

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
        response.setContentType("text/html;charset=UTF-8");

        String action = request.getParameter("action");
        String studentidStr = request.getParameter("studentid");
        int studentid = studentidStr != null && !studentidStr.equals("") ? Integer.parseInt(studentidStr) : 0;
        String firstname = request.getParameter("firstname");
        String lastname = request.getParameter("lastname");
        String yearLevelStr = request.getParameter("yearlevel");
        int yearLevel = yearLevelStr != null && !yearLevelStr.equals("") ? Integer.parseInt(yearLevelStr) : 0;
        Student student = new Student(studentid, firstname, lastname, yearLevel);

        String[] courseIds = request.getParameterValues("courses");

        List<Course> courses = new ArrayList<>();

        if (courseIds != null) {
            for (String id : courseIds) {
                Course c = courseFacade.find(Integer.parseInt(id));
                courses.add(c);
            }
        }
        student.setCourseList(courses);

        if ("Add".equalsIgnoreCase(action)) {
            studentDao.create(student);
        } else if ("Edit".equalsIgnoreCase(action)) {
            studentDao.edit(student);
        } else if ("Delete".equalsIgnoreCase(action)) {
            studentDao.delete(studentid);
        } else if ("Search".equalsIgnoreCase(action)) {
            student = studentDao.find(studentid);
        }

        request.setAttribute("student", student);
        request.setAttribute("allStudents", studentDao.findAll());
        request.setAttribute("allCourses", courseFacade.findAll());
        request.getRequestDispatcher("index.jsp").forward(request, response);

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

        request.setAttribute("allStudents", studentDao.findAll());
        request.setAttribute("allCourses", courseFacade.findAll()); // importante para el select

        request.getRequestDispatcher("index.jsp").forward(request, response);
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
