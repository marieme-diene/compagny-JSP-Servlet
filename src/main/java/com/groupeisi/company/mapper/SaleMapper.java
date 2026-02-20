package com.groupeisi.company.mapper;

import com.groupeisi.company.dto.SaleDto;
import com.groupeisi.company.entities.Sale;

public class SaleMapper {
 public static SaleDto toDto(Sale sale) {
  if (sale == null) {
   return null;
  }
  return new SaleDto(
   sale.getId(),
   sale.getDateP(),
   sale.getQuantity(),
   sale.getProduct() != null ? sale.getProduct().getRef() : null,
   sale.getProduct() != null ? sale.getProduct().getName() : null
  );
 }
 
 public static Sale toEntity(SaleDto saleDto) {
  if (saleDto == null) {
   return null;
  }
  Sale sale = new Sale();
  sale.setId(saleDto.getId());
  sale.setDateP(saleDto.getDateP());
  sale.setQuantity(saleDto.getQuantity());
  return sale;
 }
}
