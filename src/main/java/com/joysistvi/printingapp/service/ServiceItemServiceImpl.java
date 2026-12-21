package com.joysistvi.printingapp.service;

import com.joysistvi.printingapp.model.ServiceItem;
import com.joysistvi.printingapp.repository.ServiceItemRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// Service layer implementation for printing services and prices.
public class ServiceItemServiceImpl implements ServiceItemService {

    private final ServiceItemRepository serviceItemRepository;

    public ServiceItemServiceImpl(ServiceItemRepository serviceItemRepository) {
        this.serviceItemRepository = serviceItemRepository;
    }

    @Override
    public List<ServiceItem> getAllActiveServiceItems() {
        return serviceItemRepository.findAllActive();
    }

    @Override
    public List<ServiceItem> getAllArchivedServiceItems() {
        return serviceItemRepository.findAllArchived();
    }

    @Override
    public ServiceItem getServiceItemById(int id) {
        if (id <= 0) {
            System.out.println("Validation Error: Service item ID must be greater than 0.");
            return null;
        }
        return serviceItemRepository.findById(id);
    }

    @Override
    public boolean createServiceItem(String itemName, String printType, String size, String material,
                                     BigDecimal unitPrice, BigDecimal unitCost) {
        if (!isValidServiceItemInput(itemName, printType, size, material, unitPrice, unitCost)) {
            return false;
        }
        ServiceItem item = new ServiceItem(itemName.trim(), printType.trim(), size.trim(), material.trim(), unitPrice, unitCost);
        return serviceItemRepository.save(item);
    }

    @Override
    public boolean updateServiceItem(int id, String itemName, String printType, String size, String material,
                                     BigDecimal unitPrice, BigDecimal unitCost) {
        if (id <= 0) {
            System.out.println("Validation Error: Service item ID must be greater than 0.");
            return false;
        }
        if (!isValidServiceItemInput(itemName, printType, size, material, unitPrice, unitCost)) {
            return false;
        }
        ServiceItem item = new ServiceItem(id, itemName.trim(), printType.trim(), size.trim(), material.trim(),
                unitPrice, unitCost, false);
        return serviceItemRepository.update(item);
    }

    @Override
    public boolean archiveServiceItem(int id) {
        if (id <= 0) {
            System.out.println("Validation Error: Service item ID must be greater than 0.");
            return false;
        }
        return serviceItemRepository.archiveById(id);
    }

    @Override
    public boolean restoreServiceItem(int id) {
        if (id <= 0) {
            System.out.println("Validation Error: Service item ID must be greater than 0.");
            return false;
        }
        return serviceItemRepository.restoreById(id);
    }

    @Override
    public boolean deleteServiceItem(int id) {
        if (id <= 0) {
            System.out.println("Validation Error: Service item ID must be greater than 0.");
            return false;
        }
        return serviceItemRepository.deleteById(id);
    }

    @Override
    public List<ServiceItem> searchServiceItems(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            System.out.println("Validation Error: Search keyword cannot be blank.");
            return new ArrayList<>();
        }
        return serviceItemRepository.searchByItemName(keyword.trim());
    }

    private boolean isValidServiceItemInput(String itemName, String printType, String size, String material,
                                            BigDecimal unitPrice, BigDecimal unitCost) {
        if (itemName == null || itemName.trim().isEmpty()) {
            System.out.println("Validation Error: Item name cannot be blank.");
            return false;
        }
        if (printType == null || printType.trim().isEmpty()) {
            System.out.println("Validation Error: Print type cannot be blank.");
            return false;
        }
        if (size == null || size.trim().isEmpty()) {
            System.out.println("Validation Error: Size cannot be blank.");
            return false;
        }
        if (material == null || material.trim().isEmpty()) {
            System.out.println("Validation Error: Material cannot be blank.");
            return false;
        }
        if (unitPrice == null || unitPrice.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Validation Error: Unit price must be greater than 0.");
            return false;
        }
        if (unitCost == null || unitCost.compareTo(BigDecimal.ZERO) < 0) {
            System.out.println("Validation Error: Unit cost cannot be negative.");
            return false;
        }
        return true;
    }
}
