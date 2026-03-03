package com.wareops.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.wareops.config.HibernateUtil;
import com.wareops.entity.SalesOrder;

public class SalesOrderDAO {

    public void save(SalesOrder o) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.save(o);
        tx.commit();
        s.close();
    }

    public SalesOrder getById(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        SalesOrder o = s.get(SalesOrder.class, id);
        s.close();
        return o;
    }

    public void update(SalesOrder o) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.update(o);
        tx.commit();
        s.close();
    }
}
