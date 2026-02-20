package com.groupeisi.company.service;

import com.groupeisi.company.dao.ProductDao;
import com.groupeisi.company.dao.PurchaseDao;
import com.groupeisi.company.dto.PurchaseDto;
import com.groupeisi.company.entities.Product;
import com.groupeisi.company.entities.Purchase;
import com.groupeisi.company.mapper.PurchaseMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import java.util.stream.Collectors;

public class PurchaseService {
 private static final Logger logger = LoggerFactory.getLogger(PurchaseService.class);
 private PurchaseDao purchaseDao;
 private ProductDao productDao;
 
 public PurchaseService() {
  this.purchaseDao = new PurchaseDao();
  this.productDao = new ProductDao();
 }
 
 public void save(PurchaseDto purchaseDto) {
  logger.info("Saving purchase for product ref: {}", purchaseDto.getProductRef());
  try {
   Product product = productDao.findById(purchaseDto.getProductRef());
   if (product == null) {
    logger.error("Product not found with ref: {}", purchaseDto.getProductRef());
    throw new RuntimeException("Product not found");
   }
   
   Purchase purchase = PurchaseMapper.toEntity(purchaseDto);
   purchase.setProduct(product);
   purchaseDao.save(purchase);
   
   // Update product stock
   product.setStock(product.getStock() + purchaseDto.getQuantity());
   productDao.update(product);
   
   logger.info("Purchase saved successfully with id: {}", purchase.getId());
  } catch (Exception e) {
   logger.error("Error saving purchase for product ref: {}", purchaseDto.getProductRef(), e);
   throw e;
  }
 }
 
 public PurchaseDto findById(Long id) {
  logger.info("Finding purchase with id: {}", id);
  try {
   Purchase purchase = purchaseDao.findById(id);
   if (purchase == null) {
    logger.warn("Purchase not found with id: {}", id);
    return null;
   }
   logger.info("Purchase found with id: {}", id);
   return PurchaseMapper.toDto(purchase);
  } catch (Exception e) {
   logger.error("Error finding purchase with id: {}", id, e);
   throw e;
  }
 }
 
 public List<PurchaseDto> findAll() {
  logger.info("Finding all purchases");
  try {
   List<Purchase> purchases = purchaseDao.findAll();
   logger.info("Found {} purchases", purchases.size());
   return purchases.stream()
    .map(PurchaseMapper::toDto)
    .collect(Collectors.toList());
  } catch (Exception e) {
   logger.error("Error finding all purchases", e);
   throw e;
  }
 }
 
 public void update(PurchaseDto purchaseDto) {
  logger.info("Updating purchase with id: {}", purchaseDto.getId());
  try {
   Purchase purchase = purchaseDao.findById(purchaseDto.getId());
   if (purchase == null) {
    logger.error("Purchase not found with id: {}", purchaseDto.getId());
    throw new RuntimeException("Purchase not found");
   }
   
   Product product = productDao.findById(purchaseDto.getProductRef());
   if (product == null) {
    logger.error("Product not found with ref: {}", purchaseDto.getProductRef());
    throw new RuntimeException("Product not found");
   }
   
   // Update stock difference
   double quantityDiff = purchaseDto.getQuantity() - purchase.getQuantity();
   product.setStock(product.getStock() + quantityDiff);
   productDao.update(product);
   
   purchase.setDateP(purchaseDto.getDateP());
   purchase.setQuantity(purchaseDto.getQuantity());
   purchase.setProduct(product);
   purchaseDao.update(purchase);
   
   logger.info("Purchase updated successfully with id: {}", purchaseDto.getId());
  } catch (Exception e) {
   logger.error("Error updating purchase with id: {}", purchaseDto.getId(), e);
   throw e;
  }
 }
 
 public void delete(Long id) {
  logger.info("Deleting purchase with id: {}", id);
  try {
   Purchase purchase = purchaseDao.findById(id);
   if (purchase != null && purchase.getProduct() != null) {
    // Update product stock
    Product product = purchase.getProduct();
    product.setStock(product.getStock() - purchase.getQuantity());
    productDao.update(product);
   }
   purchaseDao.delete(id);
   logger.info("Purchase deleted successfully with id: {}", id);
  } catch (Exception e) {
   logger.error("Error deleting purchase with id: {}", id, e);
   throw e;
  }
 }
}
