package com.wareops.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.wareops.config.HibernateUtil;
import com.wareops.entity.Customer;

public class CustomerDAO {

    public void save(Customer c) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.save(c);
        tx.commit();
        s.close();
    }

    public Customer getById(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Customer c = s.get(Customer.class, id);
        s.close();
        return c;
    }

    public void update(Customer c) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.update(c);
        tx.commit();
        s.close();
    }

    public void delete(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        Customer c = s.get(Customer.class, id);
        if (c != null) s.delete(c);
        tx.commit();
        s.close();
    }
}
