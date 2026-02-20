package com.groupeisi.company.mapper;

import com.groupeisi.company.dto.ProductDto;
import com.groupeisi.company.entities.Product;

public class ProductMapper {
 public static ProductDto toDto(Product product) {
  if (product == null) {
   return null;
  }
  return new ProductDto(product.getRef(), product.getName(), product.getStock());
 }
 
 public static Product toEntity(ProductDto productDto) {
  if (productDto == null) {
   return null;
  }
  return new Product(productDto.getRef(), productDto.getName(), productDto.getStock());
 }
}
