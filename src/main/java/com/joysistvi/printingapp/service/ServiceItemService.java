package com.joysistvi.printingapp.service;

import com.joysistvi.printingapp.model.ServiceItem;
import java.math.BigDecimal;
import java.util.List;

// Service layer: validation and business rules for printing services and prices.
public interface ServiceItemService {

    List<ServiceItem> getAllActiveServiceItems();
    List<ServiceItem> getAllArchivedServiceItems();
    ServiceItem getServiceItemById(int id);
    boolean createServiceItem(String itemName, String printType, String size, String material,
                              BigDecimal unitPrice, BigDecimal unitCost);
    boolean updateServiceItem(int id, String itemName, String printType, String size, String material,
                              BigDecimal unitPrice, BigDecimal unitCost);
    boolean archiveServiceItem(int id);
    boolean restoreServiceItem(int id);
    boolean deleteServiceItem(int id);
    List<ServiceItem> searchServiceItems(String keyword);
}
