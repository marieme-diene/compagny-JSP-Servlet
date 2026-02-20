package com.groupeisi.company.controller;

import com.groupeisi.company.dto.PurchaseDto;
import com.groupeisi.company.service.ProductService;
import com.groupeisi.company.service.PurchaseService;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@WebServlet(name = "PurchaseServlet", urlPatterns = {"/purchases", "/purchases/add", "/purchases/delete"})
public class PurchaseServlet extends HttpServlet {
 private static final Logger logger = LoggerFactory.getLogger(PurchaseServlet.class);
 private PurchaseService purchaseService;
 private ProductService productService;
 
 @Override
 public void init() throws ServletException {
  super.init();
  purchaseService = new PurchaseService();
  productService = new ProductService();
  logger.info("PurchaseServlet initialized");
 }
 
 @Override
 protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
  logger.info("GET request to PurchaseServlet");
  try {
   List<PurchaseDto> purchases = purchaseService.findAll();
   req.setAttribute("purchases", purchases);
   req.setAttribute("products", productService.findAll());
   req.getRequestDispatcher("/purchases.jsp").forward(req, resp);
   logger.info("Purchases list displayed successfully");
  } catch (Exception e) {
   logger.error("Error displaying purchases list", e);
   req.setAttribute("error", "Error loading purchases: " + e.getMessage());
   req.getRequestDispatcher("/purchases.jsp").forward(req, resp);
  }
 }
 
 @Override
 protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
  String path = req.getServletPath();
  logger.info("POST request to PurchaseServlet: {}", path);
  
  if ("/purchases/delete".equals(path)) {
   doDelete(req, resp);
   return;
  }
  
  try {
   String dateStr = req.getParameter("dateP");
   double quantity = Double.parseDouble(req.getParameter("quantity"));
   String productRef = req.getParameter("productRef");
   
   SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
   Date dateP = sdf.parse(dateStr);
   
   PurchaseDto purchaseDto = new PurchaseDto();
   purchaseDto.setDateP(dateP);
   purchaseDto.setQuantity(quantity);
   purchaseDto.setProductRef(productRef);
   
   purchaseService.save(purchaseDto);
   
   logger.info("Purchase saved successfully for product: {}", productRef);
   resp.sendRedirect("purchases");
  } catch (Exception e) {
   logger.error("Error saving purchase", e);
   req.setAttribute("error", "Error saving purchase: " + e.getMessage());
   req.setAttribute("products", productService.findAll());
   req.getRequestDispatcher("/purchases.jsp").forward(req, resp);
  }
 }
 
 @Override
 protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
  logger.info("DELETE request to PurchaseServlet");
  try {
   Long id = Long.parseLong(req.getParameter("id"));
   purchaseService.delete(id);
   logger.info("Purchase deleted successfully: {}", id);
   resp.sendRedirect("purchases");
  } catch (Exception e) {
   logger.error("Error deleting purchase", e);
   resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error deleting purchase: " + e.getMessage());
  }
 }
}
