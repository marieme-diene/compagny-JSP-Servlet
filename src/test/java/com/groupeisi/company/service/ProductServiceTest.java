package com.groupeisi.company.service;

import com.groupeisi.company.dto.ProductDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductServiceTest {
 private ProductService productService;
 
 @BeforeEach
 public void setUp() {
  productService = new ProductService();
 }
 
 @Test
 public void testSaveProduct() {
  ProductDto productDto = new ProductDto("REF001", "Produit Test", 100.0);
  assertDoesNotThrow(() -> productService.save(productDto));
 }
 
 @Test
 public void testFindProductById() {
  ProductDto productDto = new ProductDto("REF002", "Produit Test 2", 50.0);
  productService.save(productDto);
  
  ProductDto found = productService.findById("REF002");
  assertNotNull(found);
  assertEquals("REF002", found.getRef());
  assertEquals("Produit Test 2", found.getName());
  assertEquals(50.0, found.getStock());
 }
 
 @Test
 public void testFindAllProducts() {
  productService.save(new ProductDto("REF003", "Produit 3", 30.0));
  productService.save(new ProductDto("REF004", "Produit 4", 40.0));
  
  var products = productService.findAll();
  assertNotNull(products);
  assertTrue(products.size() >= 2);
 }
 
 @Test
 public void testUpdateProduct() {
  ProductDto productDto = new ProductDto("REF005", "Produit Original", 100.0);
  productService.save(productDto);
  
  productDto.setStock(150.0);
  productDto.setName("Produit Modifié");
  assertDoesNotThrow(() -> productService.update(productDto));
  
  ProductDto updated = productService.findById("REF005");
  assertEquals(150.0, updated.getStock());
  assertEquals("Produit Modifié", updated.getName());
 }
 
 @Test
 public void testDeleteProduct() {
  ProductDto productDto = new ProductDto("REF006", "Produit à supprimer", 10.0);
  productService.save(productDto);
  
  assertDoesNotThrow(() -> productService.delete("REF006"));
  
  ProductDto deleted = productService.findById("REF006");
  assertNull(deleted);
 }
}
