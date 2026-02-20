package com.groupeisi.company.mapper;

import com.groupeisi.company.dto.PurchaseDto;
import com.groupeisi.company.entities.Purchase;

public class PurchaseMapper {
 public static PurchaseDto toDto(Purchase purchase) {
  if (purchase == null) {
   return null;
  }
  return new PurchaseDto(
   purchase.getId(),
   purchase.getDateP(),
   purchase.getQuantity(),
   purchase.getProduct() != null ? purchase.getProduct().getRef() : null,
   purchase.getProduct() != null ? purchase.getProduct().getName() : null
  );
 }
 
 public static Purchase toEntity(PurchaseDto purchaseDto) {
  if (purchaseDto == null) {
   return null;
  }
  Purchase purchase = new Purchase();
  purchase.setId(purchaseDto.getId());
  purchase.setDateP(purchaseDto.getDateP());
  purchase.setQuantity(purchaseDto.getQuantity());
  return purchase;
 }
}
