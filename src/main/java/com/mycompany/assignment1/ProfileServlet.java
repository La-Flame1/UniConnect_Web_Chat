/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment1;

/**
 *
 * @author Donell
 */


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        String currentUser = (session != null) ? (String) session.getAttribute("user") : null;
        
        if (currentUser == null) {
            resp.sendRedirect("login.html");
            return;
        }
        
        // Redirect to the static HTML page with user data
        resp.sendRedirect("profile.html?user=" + currentUser + "&section=" + 
                         (req.getParameter("section") != null ? req.getParameter("section") : "username") +
                         (req.getParameter("message") != null ? "&message=" + req.getParameter("message") : "") +
                         (req.getParameter("error") != null ? "&error=" + req.getParameter("error") : ""));
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        String currentUser = (session != null) ? (String) session.getAttribute("user") : null;
        
        if (currentUser == null) {
            resp.sendRedirect("login.html");
            return;
        }
        
        String action = req.getParameter("action");
        boolean success = false;
        
        try {
            switch (action) {
                case "update-username":
                    String newUsername = req.getParameter("new-username");
                    if (newUsername != null && !newUsername.trim().isEmpty()) {
                        // Update session with new username
                        session.setAttribute("user", newUsername.trim());
                        // Update registered user if it exists
                        if (currentUser.equals(session.getAttribute("registeredUser"))) {
                            session.setAttribute("registeredUser", newUsername.trim());
                        }
                        success = true;
                    }
                    break;
                    
                case "update-password":
                    String currentPassword = req.getParameter("current-password");
                    String newPassword = req.getParameter("new-password");
                    String confirmPassword = req.getParameter("confirm-password");
                    
                    // Basic validation
                    if (newPassword != null && confirmPassword != null && 
                        newPassword.equals(confirmPassword) && !newPassword.trim().isEmpty()) {
                        
                        // For demo purposes, we'll assume the current password is correct
                        // In a real app, you'd verify against the database
                        String registeredPass = (String) session.getAttribute("registeredPass");
                        if ("password".equals(currentPassword) || currentPassword.equals(registeredPass)) {
                            session.setAttribute("registeredPass", newPassword);
                            success = true;
                        }
                    }
                    break;
                    
                case "update-profile-pic":
                    // For demo purposes, we'll just mark it as successful
                    // In a real app, you'd handle file upload and storage
                    success = true;
                    break;
            }
            
            if (success) {
                resp.sendRedirect("profile?message=success");
            } else {
                resp.sendRedirect("profile?error=error");
            }
            
        } catch (Exception e) {
            resp.sendRedirect("profile?error=error");
        }
    }
}