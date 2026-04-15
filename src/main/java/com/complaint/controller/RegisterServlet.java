package com.complaint.controller;

import com.complaint.dao.UserDao;
import com.complaint.model.User;

import javax.servlet.http.HttpServlet;        // ✅ servlet not servelet
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class RegisterServlet extends HttpServlet {  // ✅ matches file name

    @Override                                       // ✅ capital O
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String name     = request.getParameter("name");
        String email    = request.getParameter("email");
        String password = request.getParameter("password");

        User user = new User(name, email, password);
        UserDao dao = new UserDao();               // ✅ UserDao not UserDAO

        boolean success = dao.registerUser(user);

        if (success) {
            response.getWriter().println("<h2>Registration Successful</h2>");
        } else {
            response.getWriter().println("<h2>Registration Failed</h2>");
        }
    }
}