package com.groupeisi.company.service;

import com.groupeisi.company.dao.ProductDao;
import com.groupeisi.company.dao.SaleDao;
import com.groupeisi.company.dto.SaleDto;
import com.groupeisi.company.entities.Product;
import com.groupeisi.company.entities.Sale;
import com.groupeisi.company.mapper.SaleMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import java.util.stream.Collectors;

public class SaleService {
 private static final Logger logger = LoggerFactory.getLogger(SaleService.class);
 private SaleDao saleDao;
 private ProductDao productDao;
 
 public SaleService() {
  this.saleDao = new SaleDao();
  this.productDao = new ProductDao();
 }
 
 public void save(SaleDto saleDto) {
  logger.info("Saving sale for product ref: {}", saleDto.getProductRef());
  try {
   Product product = productDao.findById(saleDto.getProductRef());
   if (product == null) {
    logger.error("Product not found with ref: {}", saleDto.getProductRef());
    throw new RuntimeException("Product not found");
   }
   
   if (product.getStock() < saleDto.getQuantity()) {
    logger.error("Insufficient stock for product ref: {}. Available: {}, Requested: {}", 
     saleDto.getProductRef(), product.getStock(), saleDto.getQuantity());
    throw new RuntimeException("Insufficient stock");
   }
   
   Sale sale = SaleMapper.toEntity(saleDto);
   sale.setProduct(product);
   saleDao.save(sale);
   
   // Update product stock
   product.setStock(product.getStock() - saleDto.getQuantity());
   productDao.update(product);
   
   logger.info("Sale saved successfully with id: {}", sale.getId());
  } catch (Exception e) {
   logger.error("Error saving sale for product ref: {}", saleDto.getProductRef(), e);
   throw e;
  }
 }
 
 public SaleDto findById(Long id) {
  logger.info("Finding sale with id: {}", id);
  try {
   Sale sale = saleDao.findById(id);
   if (sale == null) {
    logger.warn("Sale not found with id: {}", id);
    return null;
   }
   logger.info("Sale found with id: {}", id);
   return SaleMapper.toDto(sale);
  } catch (Exception e) {
   logger.error("Error finding sale with id: {}", id, e);
   throw e;
  }
 }
 
 public List<SaleDto> findAll() {
  logger.info("Finding all sales");
  try {
   List<Sale> sales = saleDao.findAll();
   logger.info("Found {} sales", sales.size());
   return sales.stream()
    .map(SaleMapper::toDto)
    .collect(Collectors.toList());
  } catch (Exception e) {
   logger.error("Error finding all sales", e);
   throw e;
  }
 }
 
 public void update(SaleDto saleDto) {
  logger.info("Updating sale with id: {}", saleDto.getId());
  try {
   Sale sale = saleDao.findById(saleDto.getId());
   if (sale == null) {
    logger.error("Sale not found with id: {}", saleDto.getId());
    throw new RuntimeException("Sale not found");
   }
   
   Product product = productDao.findById(saleDto.getProductRef());
   if (product == null) {
    logger.error("Product not found with ref: {}", saleDto.getProductRef());
    throw new RuntimeException("Product not found");
   }
   
   // Update stock difference
   double quantityDiff = sale.getQuantity() - saleDto.getQuantity();
   double newStock = product.getStock() + quantityDiff;
   if (newStock < 0) {
    logger.error("Insufficient stock for update. Available: {}, Requested change: {}", 
     product.getStock(), quantityDiff);
    throw new RuntimeException("Insufficient stock");
   }
   
   product.setStock(newStock);
   productDao.update(product);
   
   sale.setDateP(saleDto.getDateP());
   sale.setQuantity(saleDto.getQuantity());
   sale.setProduct(product);
   saleDao.update(sale);
   
   logger.info("Sale updated successfully with id: {}", saleDto.getId());
  } catch (Exception e) {
   logger.error("Error updating sale with id: {}", saleDto.getId(), e);
   throw e;
  }
 }
 
 public void delete(Long id) {
  logger.info("Deleting sale with id: {}", id);
  try {
   Sale sale = saleDao.findById(id);
   if (sale != null && sale.getProduct() != null) {
    // Update product stock
    Product product = sale.getProduct();
    product.setStock(product.getStock() + sale.getQuantity());
    productDao.update(product);
   }
   saleDao.delete(id);
   logger.info("Sale deleted successfully with id: {}", id);
  } catch (Exception e) {
   logger.error("Error deleting sale with id: {}", id, e);
   throw e;
  }
 }
}
