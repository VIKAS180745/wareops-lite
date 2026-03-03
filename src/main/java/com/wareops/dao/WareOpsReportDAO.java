package com.wareops.dao;

import java.sql.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.wareops.config.HibernateUtil;

public class WareOpsReportDAO {

    // =====================================================
    // RPT-01: Monthly Sales Revenue by Warehouse
    // =====================================================
    public List<Object[]> monthlyRevenueByWarehouse(int month, int year) {
        Session s = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "select o.warehouseId, sum(i.qty * i.sellingPrice) " +
            "from SalesOrder o, OrderItem i " +
            "where o.orderId = i.orderId " +
            "and month(o.orderDate) = :m and year(o.orderDate) = :y " +
            "and o.status <> 'CANCELLED' " +
            "group by o.warehouseId " +
            "order by sum(i.qty * i.sellingPrice) desc";

        Query<Object[]> q = s.createQuery(hql, Object[].class);
        q.setParameter("m", month);
        q.setParameter("y", year);

        List<Object[]> result = q.list();
        s.close();
        return result;
    }

    // =====================================================
    // RPT-02: Top Selling Products by Quantity
    // =====================================================
    public List<Object[]> topSellingProducts(int month, int year) {
        Session s = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "select i.productId, sum(i.qty) " +
            "from SalesOrder o, OrderItem i " +
            "where o.orderId = i.orderId " +
            "and month(o.orderDate) = :m and year(o.orderDate) = :y " +
            "and o.status <> 'CANCELLED' " +
            "group by i.productId " +
            "order by sum(i.qty) desc";

        Query<Object[]> q = s.createQuery(hql, Object[].class);
        q.setParameter("m", month);
        q.setParameter("y", year);

        List<Object[]> result = q.list();
        s.close();
        return result;
    }

    // =====================================================
    // RPT-03: Low Stock Alert
    // =====================================================
    public List<Object[]> lowStockAlert(int warehouseId) {
        Session s = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "select p.productId, " +
            "sum(case when l.movementType='IN' then l.qty else -l.qty end), " +
            "p.reorderLevel " +
            "from Product p, StockLedger l " +
            "where p.productId = l.productId " +
            "and l.warehouseId = :wid " +
            "group by p.productId, p.reorderLevel " +
            "having sum(case when l.movementType='IN' then l.qty else -l.qty end) < p.reorderLevel";

        Query<Object[]> q = s.createQuery(hql, Object[].class);
        q.setParameter("wid", warehouseId);

        List<Object[]> result = q.list();
        s.close();
        return result;
    }

    // =====================================================
    // RPT-04: Supplier Spend (Monthly Procurement)
    // =====================================================
    public List<Object[]> supplierSpend(int month, int year) {
        Session s = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "select r.supplierId, sum(pi.qty * pi.unitCost) " +
            "from PurchaseReceipt r, PurchaseItem pi " +
            "where r.receiptId = pi.receiptId " +
            "and month(r.receiptDate) = :m and year(r.receiptDate) = :y " +
            "group by r.supplierId";

        Query<Object[]> q = s.createQuery(hql, Object[].class);
        q.setParameter("m", month);
        q.setParameter("y", year);

        List<Object[]> result = q.list();
        s.close();
        return result;
    }

    // =====================================================
    // RPT-05: Inbound vs Outbound Movement (Daily)
    // =====================================================
    public List<Object[]> inboundOutbound(int warehouseId, Date from, Date to) {
        Session s = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "select l.movementDate, " +
            "sum(case when l.movementType='IN' then l.qty else 0 end), " +
            "sum(case when l.movementType='OUT' then l.qty else 0 end) " +
            "from StockLedger l " +
            "where l.warehouseId = :wid " +
            "and l.movementDate between :f and :t " +
            "group by l.movementDate " +
            "order by l.movementDate";

        Query<Object[]> q = s.createQuery(hql, Object[].class);
        q.setParameter("wid", warehouseId);
        q.setParameter("f", from);
        q.setParameter("t", to);

        List<Object[]> result = q.list();
        s.close();
        return result;
    }

    // =====================================================
    // RPT-06: Late Deliveries
    // =====================================================
    public List<Object[]> lateDeliveries(int warehouseId, Date from, Date to) {
        Session s = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "select d.dispatchId, d.orderId, o.promisedDate, d.deliveredDate, d.courier " +
            "from Dispatch d, SalesOrder o " +
            "where d.orderId = o.orderId " +
            "and d.warehouseId = :wid " +
            "and d.deliveredDate > o.promisedDate " +
            "and d.dispatchDate between :f and :t";

        Query<Object[]> q = s.createQuery(hql, Object[].class);
        q.setParameter("wid", warehouseId);
        q.setParameter("f", from);
        q.setParameter("t", to);

        List<Object[]> result = q.list();
        s.close();
        return result;
    }

    // =====================================================
    // RPT-07: Return Rate by Product
    // =====================================================
    public List<Object[]> returnRate(int warehouseId, Date from, Date to) {
        Session s = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "select r.productId, sum(r.qty) " +
            "from ReturnLog r " +
            "where r.warehouseId = :wid " +
            "and r.returnDate between :f and :t " +
            "group by r.productId";

        Query<Object[]> q = s.createQuery(hql, Object[].class);
        q.setParameter("wid", warehouseId);
        q.setParameter("f", from);
        q.setParameter("t", to);

        List<Object[]> result = q.list();
        s.close();
        return result;
    }

    // =====================================================
    // RPT-08: Customer Revenue Ranking
    // =====================================================
    public List<Object[]> customerRevenue(int month, int year) {
        Session s = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "select o.customerId, sum(i.qty * i.sellingPrice) " +
            "from SalesOrder o, OrderItem i " +
            "where o.orderId = i.orderId " +
            "and month(o.orderDate)=:m and year(o.orderDate)=:y " +
            "group by o.customerId " +
            "order by sum(i.qty * i.sellingPrice) desc";

        Query<Object[]> q = s.createQuery(hql, Object[].class);
        q.setParameter("m", month);
        q.setParameter("y", year);

        List<Object[]> result = q.list();
        s.close();
        return result;
    }

    // =====================================================
    // RPT-10: Paged Orders
    // =====================================================
    public List<?> pagedOrders(int warehouseId, int pageNo, int pageSize) {
        Session s = HibernateUtil.getSessionFactory().openSession();

        Query<?> q = s.createQuery(
            "from SalesOrder o where o.warehouseId = :wid order by o.orderDate desc");
        q.setParameter("wid", warehouseId);
        q.setFirstResult((pageNo - 1) * pageSize);
        q.setMaxResults(pageSize);

        List<?> result = q.list();
        s.close();
        return result;
    }

    // =====================================================
    // RPT-11: Bulk Close Old Returns
    // =====================================================
    public int closeOldReturns(Date cutoff) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        s.beginTransaction();

        Query<?> q = s.createQuery(
            "update ReturnLog r set r.status='CLOSED' " +
            "where r.status='OPEN' and r.returnDate < :c");

        q.setParameter("c", cutoff);
        int updated = q.executeUpdate();

        s.getTransaction().commit();
        s.close();
        return updated;
    }
}
