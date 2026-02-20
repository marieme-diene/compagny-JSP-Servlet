package com.groupeisi.company.dao;

import com.groupeisi.company.entities.Sale;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.List;

public class SaleDao {
 private SessionFactory sessionFactory;
 
 public SaleDao() {
  this.sessionFactory = HibernateUtil.getSessionFactory();
 }
 
 public void save(Sale sale) {
  Session session = sessionFactory.openSession();
  Transaction transaction = null;
  try {
   transaction = session.beginTransaction();
   session.save(sale);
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
 
 public Sale findById(Long id) {
  Session session = sessionFactory.openSession();
  try {
   return session.get(Sale.class, id);
  } finally {
   session.close();
  }
 }
 
 public List<Sale> findAll() {
  Session session = sessionFactory.openSession();
  try {
   Query<Sale> query = session.createQuery("FROM Sale", Sale.class);
   return query.getResultList();
  } finally {
   session.close();
  }
 }
 
 public void update(Sale sale) {
  Session session = sessionFactory.openSession();
  Transaction transaction = null;
  try {
   transaction = session.beginTransaction();
   session.update(sale);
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
   Sale sale = session.get(Sale.class, id);
   if (sale != null) {
    session.delete(sale);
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
