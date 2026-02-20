package com.groupeisi.company.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
 private static final Logger logger = LoggerFactory.getLogger(LogoutServlet.class);
 
 @Override
 protected void doGet(HttpServletRequest req, HttpServletResponse resp)
 throws ServletException, IOException {
  String user = (String) req.getSession().getAttribute("user");
  logger.info("User {} logging out", user);
  req.getSession().invalidate();
  resp.sendRedirect("index.jsp");
 }
}
