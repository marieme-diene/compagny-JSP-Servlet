package com.groupeisi.company.dao;

import com.groupeisi.company.entities.Purchase;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.List;

public class PurchaseDao {
 private SessionFactory sessionFactory;
 
 public PurchaseDao() {
  this.sessionFactory = HibernateUtil.getSessionFactory();
 }
 
 public void save(Purchase purchase) {
  Session session = sessionFactory.openSession();
  Transaction transaction = null;
  try {
   transaction = session.beginTransaction();
   session.save(purchase);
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
 
 public Purchase findById(Long id) {
  Session session = sessionFactory.openSession();
  try {
   return session.get(Purchase.class, id);
  } finally {
   session.close();
  }
 }
 
 public List<Purchase> findAll() {
  Session session = sessionFactory.openSession();
  try {
   Query<Purchase> query = session.createQuery("FROM Purchase", Purchase.class);
   return query.getResultList();
  } finally {
   session.close();
  }
 }
 
 public void update(Purchase purchase) {
  Session session = sessionFactory.openSession();
  Transaction transaction = null;
  try {
   transaction = session.beginTransaction();
   session.update(purchase);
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
 
 public void delete(Long id) {
  Session session = sessionFactory.openSession();
  Transaction transaction = null;
  try {
   transaction = session.beginTransaction();
   Purchase purchase = session.get(Purchase.class, id);
   if (purchase != null) {
    session.delete(purchase);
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
