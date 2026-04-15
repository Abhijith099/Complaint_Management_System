package com.complaint.controller;

import com.complaint.util.DBConnection;
import java.io.IOException;
import java.sql.Connection;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class TestDBServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html");

        try {
            Connection con = DBConnection.getConnection();

            if (con != null) {
                response.getWriter().println("<h2>Database Connected Successfully!</h2>");
                con.close();
            } else {
                response.getWriter().println("<h2>Database Connection Failed!</h2>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<h2>Error while connecting to database</h2>");
        }
    }
}
