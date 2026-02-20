package com.groupeisi.company.controller;

import com.groupeisi.company.dto.ProductDto;
import com.groupeisi.company.service.ProductService;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "ProductServlet", urlPatterns = {"/products", "/products/add", "/products/delete"})
public class ProductServlet extends HttpServlet {
 private static final Logger logger = LoggerFactory.getLogger(ProductServlet.class);
 private ProductService productService;
 
 @Override
 public void init() throws ServletException {
  super.init();
  productService = new ProductService();
  logger.info("ProductServlet initialized");
 }
 
 @Override
 protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
  logger.info("GET request to ProductServlet");
  try {
   List<ProductDto> products = productService.findAll();
   req.setAttribute("products", products);
   req.getRequestDispatcher("/products.jsp").forward(req, resp);
   logger.info("Products list displayed successfully");
  } catch (Exception e) {
   logger.error("Error displaying products list", e);
   req.setAttribute("error", "Error loading products: " + e.getMessage());
   req.getRequestDispatcher("/products.jsp").forward(req, resp);
  }
 }
 
 @Override
 protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
  String path = req.getServletPath();
  logger.info("POST request to ProductServlet: {}", path);
  
  if ("/products/delete".equals(path)) {
   doDelete(req, resp);
   return;
  }
  
  try {
   String ref = req.getParameter("ref");
   String name = req.getParameter("name");
   double stock = Double.parseDouble(req.getParameter("stock"));
   
   ProductDto productDto = new ProductDto(ref, name, stock);
   productService.save(productDto);
   
   logger.info("Product saved successfully: {}", ref);
   resp.sendRedirect("products");
  } catch (Exception e) {
   logger.error("Error saving product", e);
   req.setAttribute("error", "Error saving product: " + e.getMessage());
   req.getRequestDispatcher("/products.jsp").forward(req, resp);
  }
 }
 
 @Override
 protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
  logger.info("DELETE request to ProductServlet");
  try {
   String ref = req.getParameter("ref");
   productService.delete(ref);
   logger.info("Product deleted successfully: {}", ref);
   resp.sendRedirect("products");
  } catch (Exception e) {
   logger.error("Error deleting product", e);
   resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error deleting product: " + e.getMessage());
  }
 }
}
