package com.wareops.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.wareops.config.HibernateUtil;
import com.wareops.entity.OrderItem;

public class OrderItemDAO {

    public void save(OrderItem i) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.save(i);
        tx.commit();
        s.close();
    }
}
