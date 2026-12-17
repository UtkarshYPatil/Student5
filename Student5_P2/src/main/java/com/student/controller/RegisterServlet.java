package com.student.controller;

import com.student.dao.StudentDAO;
import com.student.model.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private final StudentDAO dao = new StudentDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String rollNo = request.getParameter("rollNo");
        String name = request.getParameter("name");
        String gender = request.getParameter("gender");
        String course = request.getParameter("course");
        String semester = request.getParameter("semester");
        String email = request.getParameter("email");
        String city = request.getParameter("city");

        try {
            String error = validate(rollNo, name, gender, course, semester, email, city);
            if (error == null && dao.rollExists(rollNo.trim())) {
                error = "Roll number " + rollNo + " is already registered.";
            }
            if (error != null) {
                fail(request, response, error);
                return;
            }

            Student s = new Student(rollNo.trim(), name.trim(), gender, course, Integer.parseInt(semester),
                    email.trim(), city.trim());
            dao.save(s);

            request.setAttribute("student", s);
            request.setAttribute("students", dao.findAll());
            request.getRequestDispatcher("/WEB-INF/views/success.jsp").forward(request, response);
        } catch (SQLException e) {
            fail(request, response, "Database error: " + e.getMessage());
        }
    }

    // returns an error message, or null if everything is fine
    private String validate(String rollNo, String name, String gender, String course,
                            String semester, String email, String city) {
        if (isEmpty(rollNo) || isEmpty(name) || isEmpty(gender) || isEmpty(course)
                || isEmpty(semester) || isEmpty(email) || isEmpty(city)) {
            return "All fields are required.";
        }
        if (!email.trim().matches("[^@\\s]+@[^@\\s]+\\.[a-zA-Z]{2,}")) return "Please enter a valid email address.";
        if (!semester.matches("[1-8]")) return "Semester must be between 1 and 8.";
        return null;
    }

    private void fail(HttpServletRequest request, HttpServletResponse response, String error) throws ServletException, IOException {
        request.setAttribute("error", error);
        request.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(request, response);
    }

    private boolean isEmpty(String s) {
        return s == null || s.isBlank();
    }
}
