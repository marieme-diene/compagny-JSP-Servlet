package com.groupeisi.company.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;

@WebServlet("/welcome")
public class WelcomeServlet extends HttpServlet {
 private static final Logger logger = LoggerFactory.getLogger(WelcomeServlet.class);
 
 @Override
 protected void doGet(HttpServletRequest req, HttpServletResponse resp)
 throws ServletException, IOException {
  String user = (String) req.getSession().getAttribute("user");
  logger.info("Welcome page accessed by user: {}", user);
  req.getRequestDispatcher("welcome.jsp").forward(req, resp);
 }
}
