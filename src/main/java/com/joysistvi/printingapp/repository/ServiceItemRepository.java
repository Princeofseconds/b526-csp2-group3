package com.joysistvi.printingapp.repository;

import com.joysistvi.printingapp.model.ServiceItem;
import java.util.List;

// Repository layer: database access for printing services, prices, and costs.
public interface ServiceItemRepository {

    List<ServiceItem> findAllActive();
    List<ServiceItem> findAllArchived();
    boolean save(ServiceItem serviceItem);
    boolean update(ServiceItem serviceItem);
    boolean archiveById(int id);
    boolean restoreById(int id);
    boolean deleteById(int id);
    ServiceItem findById(int id);
    List<ServiceItem> searchByItemName(String keyword);
}
