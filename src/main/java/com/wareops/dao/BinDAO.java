package com.wareops.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.wareops.config.HibernateUtil;
import com.wareops.entity.Bin;

public class BinDAO {

    public void save(Bin b) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();

        s.save(b);

        tx.commit();
        s.close();
    }

    public Bin getById(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Bin b = s.get(Bin.class, id);
        s.close();
        return b;
    }

    public void update(Bin b) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();

        s.update(b);

        tx.commit();
        s.close();
    }

    public void delete(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();

        Bin b = s.get(Bin.class, id);
        if (b != null) {
            s.delete(b);
        }

        tx.commit();
        s.close();
    }
}
