package com.groupeisi.company.controller;

import com.groupeisi.company.dto.SaleDto;
import com.groupeisi.company.service.ProductService;
import com.groupeisi.company.service.SaleService;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@WebServlet(name = "SaleServlet", urlPatterns = {"/sales", "/sales/add", "/sales/delete"})
public class SaleServlet extends HttpServlet {
 private static final Logger logger = LoggerFactory.getLogger(SaleServlet.class);
 private SaleService saleService;
 private ProductService productService;
 
 @Override
 public void init() throws ServletException {
  super.init();
  saleService = new SaleService();
  productService = new ProductService();
  logger.info("SaleServlet initialized");
 }
 
 @Override
 protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
  logger.info("GET request to SaleServlet");
  try {
   List<SaleDto> sales = saleService.findAll();
   req.setAttribute("sales", sales);
   req.setAttribute("products", productService.findAll());
   req.getRequestDispatcher("/sales.jsp").forward(req, resp);
   logger.info("Sales list displayed successfully");
  } catch (Exception e) {
   logger.error("Error displaying sales list", e);
   req.setAttribute("error", "Error loading sales: " + e.getMessage());
   req.getRequestDispatcher("/sales.jsp").forward(req, resp);
  }
 }
 
 @Override
 protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
  String path = req.getServletPath();
  logger.info("POST request to SaleServlet: {}", path);
  
  if ("/sales/delete".equals(path)) {
   doDelete(req, resp);
   return;
  }
  
  try {
   String dateStr = req.getParameter("dateP");
   double quantity = Double.parseDouble(req.getParameter("quantity"));
   String productRef = req.getParameter("productRef");
   
   SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
   Date dateP = sdf.parse(dateStr);
   
   SaleDto saleDto = new SaleDto();
   saleDto.setDateP(dateP);
   saleDto.setQuantity(quantity);
   saleDto.setProductRef(productRef);
   
   saleService.save(saleDto);
   
   logger.info("Sale saved successfully for product: {}", productRef);
   resp.sendRedirect("sales");
  } catch (Exception e) {
   logger.error("Error saving sale", e);
   req.setAttribute("error", "Error saving sale: " + e.getMessage());
   req.setAttribute("products", productService.findAll());
   req.getRequestDispatcher("/sales.jsp").forward(req, resp);
  }
 }
 
 @Override
 protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
  logger.info("DELETE request to SaleServlet");
  try {
   Long id = Long.parseLong(req.getParameter("id"));
   saleService.delete(id);
   logger.info("Sale deleted successfully: {}", id);
   resp.sendRedirect("sales");
  } catch (Exception e) {
   logger.error("Error deleting sale", e);
   resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error deleting sale: " + e.getMessage());
  }
 }
}
