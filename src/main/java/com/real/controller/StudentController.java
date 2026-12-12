package com.real.controller;

import com.real.dao.StudentDao;
import com.real.entity.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/student")
public class StudentController extends HttpServlet {

    private StudentDao studentDao;

    @Override
    public void init() {
        studentDao = new StudentDao();
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null) {
            action = "list";
        }

        switch (action) {

            case "delete":
                deleteStudent(request, response);
                break;

            case "edit":
                editStudent(request, response);
                break;

            case "list":
            default:
                listStudent(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("update".equals(action)) {
            updateStudent(request, response);
        } else {
            addStudent(request, response);
        }
    }

    // ADD STUDENT
    private void addStudent(HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String course = request.getParameter("course");

        Student student = new Student();

        student.setName(name);
        student.setEmail(email);
        student.setCourse(course);

        studentDao.saveStudent(student);

        response.sendRedirect("student?action=list");
    }

    // SHOW ALL STUDENTS
    private void listStudent(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute(
                "students",
                studentDao.getAllStudents()
        );

        request.getRequestDispatcher("index.jsp")
                .forward(request, response);
    }

    // EDIT STUDENT
    private void editStudent(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(
                request.getParameter("id")
        );

        Student student =
                studentDao.getStudentById(id);

        request.setAttribute("student", student);

        request.setAttribute(
                "students",
                studentDao.getAllStudents()
        );

        request.getRequestDispatcher("index.jsp")
                .forward(request, response);
    }

    // UPDATE STUDENT
    private void updateStudent(HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        int id = Integer.parseInt(
                request.getParameter("id")
        );

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String course = request.getParameter("course");

        Student student = new Student();

        student.setId(id);
        student.setName(name);
        student.setEmail(email);
        student.setCourse(course);

        studentDao.updateStudent(student);

        response.sendRedirect("student?action=list");
    }

    // DELETE STUDENT
    private void deleteStudent(HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        int id = Integer.parseInt(
                request.getParameter("id")
        );

        studentDao.deleteStudent(id);

        response.sendRedirect("student?action=list");
    }
}