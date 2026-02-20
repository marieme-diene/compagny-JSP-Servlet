package com.groupeisi.company.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
 private static final Logger logger = LoggerFactory.getLogger(LoginServlet.class);
 
 @Override
 protected void doGet(HttpServletRequest req, HttpServletResponse resp)
 throws ServletException, IOException {
  logger.info("Loading login page");
  req.getRequestDispatcher("index.jsp").forward(req, resp);
 }
 
 @Override
 protected void doPost(HttpServletRequest req, HttpServletResponse resp)
 throws ServletException, IOException {
  String username = req.getParameter("username");
  String password = req.getParameter("password");
  
  logger.info("Login attempt for user: {}", username);
  
  if("admin".equals(username) && "admin".equals(password)){
   req.getSession().setAttribute("user", username);
   logger.info("User {} logged in successfully", username);
   resp.sendRedirect("welcome");
  } else {
   logger.warn("Failed login attempt for user: {}", username);
   req.setAttribute("error", "Identifiants incorrects");
   req.getRequestDispatcher("index.jsp").forward(req, resp);
  }
 }
}
