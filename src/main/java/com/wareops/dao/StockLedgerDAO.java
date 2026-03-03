package com.wareops.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.wareops.config.HibernateUtil;
import com.wareops.entity.StockLedger;

public class StockLedgerDAO {

    public void save(StockLedger l) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.save(l);
        tx.commit();
        s.close();
    }
}
