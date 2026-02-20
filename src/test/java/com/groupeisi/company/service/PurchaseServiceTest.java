package com.groupeisi.company.service;

import com.groupeisi.company.dto.ProductDto;
import com.groupeisi.company.dto.PurchaseDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.*;

public class PurchaseServiceTest {
 private PurchaseService purchaseService;
 private ProductService productService;
 
 @BeforeEach
 public void setUp() {
  purchaseService = new PurchaseService();
  productService = new ProductService();
 }
 
 @Test
 public void testSavePurchase() {
  // Create product first
  ProductDto productDto = new ProductDto("PURCH001", "Produit Achat", 100.0);
  productService.save(productDto);
  
  PurchaseDto purchaseDto = new PurchaseDto();
  purchaseDto.setDateP(new Date());
  purchaseDto.setQuantity(50.0);
  purchaseDto.setProductRef("PURCH001");
  
  assertDoesNotThrow(() -> purchaseService.save(purchaseDto));
  
  // Verify stock was updated
  ProductDto updatedProduct = productService.findById("PURCH001");
  assertEquals(150.0, updatedProduct.getStock());
 }
 
 @Test
 public void testFindAllPurchases() {
  var purchases = purchaseService.findAll();
  assertNotNull(purchases);
 }
 
 @Test
 public void testPurchaseWithNonExistentProduct() {
  PurchaseDto purchaseDto = new PurchaseDto();
  purchaseDto.setDateP(new Date());
  purchaseDto.setQuantity(10.0);
  purchaseDto.setProductRef("NONEXISTENT");
  
  assertThrows(Exception.class, () -> purchaseService.save(purchaseDto));
 }
}
