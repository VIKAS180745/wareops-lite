package com.wareops.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.wareops.config.HibernateUtil;
import com.wareops.entity.Supplier;

public class SupplierDAO {

    public void save(Supplier s1) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.save(s1);
        tx.commit();
        s.close();
    }

    public Supplier getById(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Supplier s1 = s.get(Supplier.class, id);
        s.close();
        return s1;
    }

    public void update(Supplier s1) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.update(s1);
        tx.commit();
        s.close();
    }

    public void delete(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        Supplier s1 = s.get(Supplier.class, id);
        if (s1 != null) s.delete(s1);
        tx.commit();
        s.close();
    }
}
