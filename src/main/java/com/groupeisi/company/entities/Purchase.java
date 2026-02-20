package com.groupeisi.company.entities;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "purchases")
public class Purchase {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;
 
 @Temporal(TemporalType.DATE)
 @Column(name = "date_p")
 private Date dateP;
 
 private double quantity;
 
 @ManyToOne
 @JoinColumn(name = "product_ref")
 private Product product;
 
 public Purchase() {
 }
 
 public Purchase(Date dateP, double quantity, Product product) {
  this.dateP = dateP;
  this.quantity = quantity;
  this.product = product;
 }
 
 public Long getId() {
  return id;
 }
 
 public void setId(Long id) {
  this.id = id;
 }
 
 public Date getDateP() {
  return dateP;
 }
 
 public void setDateP(Date dateP) {
  this.dateP = dateP;
 }
 
 public double getQuantity() {
  return quantity;
 }
 
 public void setQuantity(double quantity) {
  this.quantity = quantity;
 }
 
 public Product getProduct() {
  return product;
 }
 
 public void setProduct(Product product) {
  this.product = product;
 }
}
