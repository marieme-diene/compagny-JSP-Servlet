package com.groupeisi.company.service;

import com.groupeisi.company.dao.ProductDao;
import com.groupeisi.company.dto.ProductDto;
import com.groupeisi.company.entities.Product;
import com.groupeisi.company.mapper.ProductMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import java.util.stream.Collectors;

public class ProductService {
 private static final Logger logger = LoggerFactory.getLogger(ProductService.class);
 private ProductDao productDao;
 
 public ProductService() {
  this.productDao = new ProductDao();
 }
 
 public void save(ProductDto productDto) {
  logger.info("Saving product with ref: {}", productDto.getRef());
  try {
   Product product = ProductMapper.toEntity(productDto);
   productDao.save(product);
   logger.info("Product saved successfully with ref: {}", productDto.getRef());
  } catch (Exception e) {
   logger.error("Error saving product with ref: {}", productDto.getRef(), e);
   throw e;
  }
 }
 
 public ProductDto findById(String ref) {
  logger.info("Finding product with ref: {}", ref);
  try {
   Product product = productDao.findById(ref);
   if (product == null) {
    logger.warn("Product not found with ref: {}", ref);
    return null;
   }
   logger.info("Product found with ref: {}", ref);
   return ProductMapper.toDto(product);
  } catch (Exception e) {
   logger.error("Error finding product with ref: {}", ref, e);
   throw e;
  }
 }
 
 public List<ProductDto> findAll() {
  logger.info("Finding all products");
  try {
   List<Product> products = productDao.findAll();
   logger.info("Found {} products", products.size());
   return products.stream()
    .map(ProductMapper::toDto)
    .collect(Collectors.toList());
  } catch (Exception e) {
   logger.error("Error finding all products", e);
   throw e;
  }
 }
 
 public void update(ProductDto productDto) {
  logger.info("Updating product with ref: {}", productDto.getRef());
  try {
   Product product = ProductMapper.toEntity(productDto);
   productDao.update(product);
   logger.info("Product updated successfully with ref: {}", productDto.getRef());
  } catch (Exception e) {
   logger.error("Error updating product with ref: {}", productDto.getRef(), e);
   throw e;
  }
 }
 
 public void delete(String ref) {
  logger.info("Deleting product with ref: {}", ref);
  try {
   productDao.delete(ref);
   logger.info("Product deleted successfully with ref: {}", ref);
  } catch (Exception e) {
   logger.error("Error deleting product with ref: {}", ref, e);
   throw e;
  }
 }
}
