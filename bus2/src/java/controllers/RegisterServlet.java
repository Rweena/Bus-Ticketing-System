/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

/**
 *
 * @author PC
 */


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import models.User;
import models.UserDAO;

import java.io.IOException;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    private UserDAO userDao;

    @Override
    public void init() {
        userDao = new UserDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String role = req.getParameter("role");
        if (role == null || (!role.equals("ADMIN") && !role.equals("PASSENGER"))) {
            role = "PASSENGER"; // default
        }
        req.setAttribute("userRole", role);
        req.getRequestDispatcher("/auth/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String email = req.getParameter("email");
        String firstName = req.getParameter("firstName");
        String lastName = req.getParameter("lastName");
        String role = req.getParameter("role");  // get role from hidden input

        if (role == null || (!role.equals("ADMIN") && !role.equals("PASSENGER"))) {
            role = "PASSENGER"; // default
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(password); // no hashing for now, just store raw
        user.setEmail(email);
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setUserType(role); // ADMIN or PASSENGER
        user.setUserCategory("REGULAR"); // You can extend logic here
        user.setActive(true);

        if (userDao.createUser(user)) {
            resp.sendRedirect(req.getContextPath() + "/auth/login.jsp?registerSuccess=true");
        } else {
            req.setAttribute("error", "Registration failed, please try again.");
            req.setAttribute("userRole", role); // preserve role on error
            req.getRequestDispatcher("/auth/register.jsp").forward(req, resp);
        }
    }
}
