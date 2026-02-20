package com.groupeisi.company.service;

import com.groupeisi.company.dto.ProductDto;
import com.groupeisi.company.dto.SaleDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.*;

public class SaleServiceTest {
 private SaleService saleService;
 private ProductService productService;
 
 @BeforeEach
 public void setUp() {
  saleService = new SaleService();
  productService = new ProductService();
 }
 
 @Test
 public void testSaveSale() {
  // Create product first with sufficient stock
  ProductDto productDto = new ProductDto("SALE001", "Produit Vente", 100.0);
  productService.save(productDto);
  
  SaleDto saleDto = new SaleDto();
  saleDto.setDateP(new Date());
  saleDto.setQuantity(30.0);
  saleDto.setProductRef("SALE001");
  
  assertDoesNotThrow(() -> saleService.save(saleDto));
  
  // Verify stock was updated
  ProductDto updatedProduct = productService.findById("SALE001");
  assertEquals(70.0, updatedProduct.getStock());
 }
 
 @Test
 public void testSaleWithInsufficientStock() {
  // Create product with low stock
  ProductDto productDto = new ProductDto("SALE002", "Produit Stock Faible", 10.0);
  productService.save(productDto);
  
  SaleDto saleDto = new SaleDto();
  saleDto.setDateP(new Date());
  saleDto.setQuantity(50.0); // More than available
  saleDto.setProductRef("SALE002");
  
  assertThrows(Exception.class, () -> saleService.save(saleDto));
 }
 
 @Test
 public void testFindAllSales() {
  var sales = saleService.findAll();
  assertNotNull(sales);
 }
 
 @Test
 public void testSaleWithNonExistentProduct() {
  SaleDto saleDto = new SaleDto();
  saleDto.setDateP(new Date());
  saleDto.setQuantity(10.0);
  saleDto.setProductRef("NONEXISTENT");
  
  assertThrows(Exception.class, () -> saleService.save(saleDto));
 }
}
