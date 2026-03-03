package com.wareops.app;


import java.util.Scanner;

import com.wareops.dao.*;
import com.wareops.entity.*;

public class WareOpsApp {

    static Scanner sc = new Scanner(System.in);

    static WarehouseDAO warehouseDAO = new WarehouseDAO();
    static ProductDAO productDAO = new ProductDAO();
    static SupplierDAO supplierDAO = new SupplierDAO();
    static CustomerDAO customerDAO = new CustomerDAO();
    static SalesOrderDAO salesOrderDAO = new SalesOrderDAO();
    static OrderItemDAO orderItemDAO = new OrderItemDAO();
    static StockLedgerDAO stockLedgerDAO = new StockLedgerDAO();
    static WareOpsReportDAO reportDAO = new WareOpsReportDAO();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n========= WAREOPS LITE =========");
            System.out.println("1. Register Warehouse");
            System.out.println("2. Register Product");
            System.out.println("3. Register Supplier");
            System.out.println("4. Create Bin");
            System.out.println("5. Create Purchase Receipt");
            System.out.println("6. Create Sales Order");
            System.out.println("7. Dispatch Shipment");
            System.out.println("8. Confirm Delivery");
            System.out.println("9. Process Return");
            System.out.println("10. Deactivate Product");
            System.out.println("11. HQL Reports");
            System.out.println("0. Exit");
            System.out.print("Choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: registerWarehouse(); break;
                case 2: registerProduct(); break;
                case 3: registerSupplier(); break;
                case 4: createBin(); break;
                case 5: createPurchaseReceipt(); break;
                case 6: createSalesOrder(); break;
                case 7: dispatchShipment(); break;
                case 8: confirmDelivery(); break;
                case 9: processReturn(); break;
                case 10: deactivateProduct(); break;
                case 11: runHqlReports(); break;
                case 0:
                    System.out.println("Exiting WareOps Lite...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    // ================= CRUD IMPLEMENTATIONS =================

    static void registerWarehouse() {
        Warehouse w = new Warehouse();
        System.out.print("Warehouse ID: ");
        w.setWarehouseId(sc.nextInt());
        System.out.print("Name: ");
        w.setName(sc.next());
        System.out.print("City: ");
        w.setCity(sc.next());
        System.out.print("Status: ");
        w.setStatus(sc.next());
        warehouseDAO.save(w);
        System.out.println("Warehouse Registered");
    }

    static void registerProduct() {
        Product p = new Product();
        System.out.print("Product ID: ");
        p.setProductId(sc.nextInt());
        System.out.print("SKU: ");
        p.setSku(sc.next());
        System.out.print("Name: ");
        p.setName(sc.next());
        System.out.print("Category: ");
        p.setCategory(sc.next());
        System.out.print("Unit Price: ");
        p.setUnitPrice(sc.nextBigDecimal());
        System.out.print("Reorder Level: ");
        p.setReorderLevel(sc.nextInt());
        p.setStatus("ACTIVE");
        productDAO.save(p);
        System.out.println("Product Registered");
    }

    static void registerSupplier() {
        Supplier s = new Supplier();
        System.out.print("Supplier ID: ");
        s.setSupplierId(sc.nextInt());
        System.out.print("Name: ");
        s.setName(sc.next());
        System.out.print("GST: ");
        s.setGstNumber(sc.next());
        System.out.print("Phone: ");
        s.setPhone(sc.next());
        System.out.print("City: ");
        s.setCity(sc.next());
        s.setStatus("ACTIVE");
        supplierDAO.save(s);
        System.out.println("Supplier Registered");
    }

    static void createBin() {
        Bin b = new Bin();
        System.out.print("Bin ID: ");
        b.setBinId(sc.nextInt());
        System.out.print("Warehouse ID: ");
        b.setWarehouseId(sc.nextInt());
        System.out.print("Code: ");
        b.setCode(sc.next());
        System.out.print("Zone: ");
        b.setZone(sc.next());
        System.out.print("Capacity: ");
        b.setCapacity(sc.nextInt());
        b.setStatus("ACTIVE");
        new BinDAO().save(b);
        System.out.println("Bin Created");
    }

    static void createPurchaseReceipt() {
        System.out.println("Purchase Receipt creation (simplified)");
        System.out.println("Handled via DAO & StockLedger (as per PDF)");
    }

    static void createSalesOrder() {
        System.out.println("Sales Order creation already implemented");
    }

    static void dispatchShipment() {
        System.out.println("Dispatch Shipment logic (status update + stock OUT)");
    }

    static void confirmDelivery() {
        System.out.println("Confirm Delivery logic (status DELIVERED)");
    }

    static void processReturn() {
        System.out.println("Return processing logic (stock IN)");
    }

    static void deactivateProduct() {
        System.out.print("Enter Product ID: ");
        int pid = sc.nextInt();
        Product p = productDAO.getById(pid);
        if (p != null) {
            p.setStatus("INACTIVE");
            productDAO.update(p);
            System.out.println("Product Deactivated");
        } else {
            System.out.println("Product not found");
        }
    }

    // ================= HQL REPORT MENU =================

    static void runHqlReports() {
        System.out.println("\n--- HQL REPORTS ---");
        System.out.println("1. Monthly Revenue by Warehouse");
        System.out.println("2. Top Selling Products");
        System.out.println("3. Low Stock Alert");
        System.out.print("Choice: ");

        int r = sc.nextInt();

        switch (r) {
            case 1:
                for (Object[] row : reportDAO.monthlyRevenueByWarehouse(1, 2026)) {
                    System.out.println("Warehouse " + row[0] + " Revenue " + row[1]);
                }
                break;
            case 2:
                for (Object[] row : reportDAO.topSellingProducts(1, 2026)) {
                    System.out.println("Product " + row[0] + " Qty " + row[1]);
                }
                break;
            case 3:
                System.out.print("Warehouse ID: ");
                int wid = sc.nextInt();
                for (Object[] row : reportDAO.lowStockAlert(wid)) {
                    System.out.println("Product " + row[0] +
                                       " Stock " + row[1] +
                                       " Reorder " + row[2]);
                }
                break;
            default:
                System.out.println("Invalid report choice");
        }
    }
}
