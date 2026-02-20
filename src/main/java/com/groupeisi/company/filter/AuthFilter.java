package com.groupeisi.company.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;

@WebFilter(urlPatterns = {"/welcome", "/products", "/products/*", "/purchases", "/purchases/*", "/sales", "/sales/*"})
public class AuthFilter implements Filter {
 private static final Logger logger = LoggerFactory.getLogger(AuthFilter.class);
 
 @Override
 public void init(FilterConfig filterConfig) throws ServletException {
  logger.info("AuthFilter initialized");
 }
 
 @Override
 public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
   throws IOException, ServletException {
  HttpServletRequest httpRequest = (HttpServletRequest) request;
  HttpServletResponse httpResponse = (HttpServletResponse) response;
  HttpSession session = httpRequest.getSession(false);
  
  String uri = httpRequest.getRequestURI();
  logger.debug("Filtering request to: {}", uri);
  
  boolean loggedIn = session != null && session.getAttribute("user") != null;
  
  if (!loggedIn) {
   logger.warn("Unauthorized access attempt to: {}", uri);
   httpResponse.sendRedirect(httpRequest.getContextPath() + "/index.jsp");
   return;
  }
  
  logger.debug("User authenticated, allowing access to: {}", uri);
  chain.doFilter(request, response);
 }
 
 @Override
 public void destroy() {
  logger.info("AuthFilter destroyed");
 }
}
