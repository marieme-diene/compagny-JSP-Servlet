package com.groupeisi.company.dao;

import com.groupeisi.company.entities.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.List;

public class ProductDao {
 private SessionFactory sessionFactory;
 
 public ProductDao() {
  this.sessionFactory = HibernateUtil.getSessionFactory();
 }
 
 public void save(Product product) {
  Session session = sessionFactory.openSession();
  Transaction transaction = null;
  try {
   transaction = session.beginTransaction();
   session.save(product);
   transaction.commit();
  } catch (Exception e) {
   if (transaction != null) {
    transaction.rollback();
   }
   throw e;
  } finally {
   session.close();
  }
 }
 
 public Product findById(String ref) {
  Session session = sessionFactory.openSession();
  try {
   return session.get(Product.class, ref);
  } finally {
   session.close();
  }
 }
 
 public List<Product> findAll() {
  Session session = sessionFactory.openSession();
  try {
   Query<Product> query = session.createQuery("FROM Product", Product.class);
   return query.getResultList();
  } finally {
   session.close();
  }
 }
 
 public void update(Product product) {
  Session session = sessionFactory.openSession();
  Transaction transaction = null;
  try {
   transaction = session.beginTransaction();
   session.update(product);
   transaction.commit();
  } catch (Exception e) {
   if (transaction != null) {
    transaction.rollback();
   }
   throw e;
  } finally {
   session.close();
  }
 }
 
 public void delete(String ref) {
  Session session = sessionFactory.openSession();
  Transaction transaction = null;
  try {
   transaction = session.beginTransaction();
   Product product = session.get(Product.class, ref);
   if (product != null) {
    session.delete(product);
   }
   transaction.commit();
  } catch (Exception e) {
   if (transaction != null) {
    transaction.rollback();
   }
   throw e;
  } finally {
   session.close();
  }
 }
}
