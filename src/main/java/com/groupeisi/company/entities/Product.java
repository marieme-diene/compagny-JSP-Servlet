package com.groupeisi.company.entities;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "products")
public class Product {
 @Id
 private String ref;
 private String name;
 private double stock;
 
 @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
 private List<Purchase> purchases;
 
 @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
 private List<Sale> sales;
 
 public Product() {
 }
 
 public Product(String ref, String name, double stock) {
  this.ref = ref;
  this.name = name;
  this.stock = stock;
 }
 
 public String getRef() {
  return ref;
 }
 
 public void setRef(String ref) {
  this.ref = ref;
 }
 
 public String getName() {
  return name;
 }
 
 public void setName(String name) {
  this.name = name;
 }
 
 public double getStock() {
  return stock;
 }
 
 public void setStock(double stock) {
  this.stock = stock;
 }
 
 public List<Purchase> getPurchases() {
  return purchases;
 }
 
 public void setPurchases(List<Purchase> purchases) {
  this.purchases = purchases;
 }
 
 public List<Sale> getSales() {
  return sales;
 }
 
 public void setSales(List<Sale> sales) {
  this.sales = sales;
 }
}
