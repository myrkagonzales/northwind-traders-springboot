package com.pluralsight.northwindtradersspringboot.service;


import com.pluralsight.northwindtradersspringboot.model.Supplier;
import com.pluralsight.northwindtradersspringboot.repository.SupplierRepository;
import org.springframework.stereotype.Service;

@Service
public class SupplierService {

    private SupplierRepository supplierRepository;

    // pass the repository in the service
    public SupplierService(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }
    // get all suppliers from the database
    public Supplier createSupplier(Supplier supplier) {
        return supplierRepository.save(supplier);
    }

    // update an existing supplier using id
    public Supplier updateSupplier(Long id, Supplier supplier) {
        Supplier existingSupplier = supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Supplier not found"));

        existingSupplier.setCompanyName(supplier.getCompanyName());
        existingSupplier.setContactName(supplier.getContactName());
        existingSupplier.setContactTitle(supplier.getContactTitle());
        existingSupplier.setAddress(supplier.getAddress());
        existingSupplier.setCity(supplier.getCity());
        existingSupplier.setRegion(supplier.getRegion());
        existingSupplier.setPostalCode(supplier.getPostalCode());
        existingSupplier.setCountry(supplier.getCountry());
        existingSupplier.setPhone(supplier.getPhone());
        existingSupplier.setFax(supplier.getFax());
        existingSupplier.setHomePage(supplier.getHomePage());

        return supplierRepository.save(existingSupplier);
    }
    // delete a supplier using its id
    public void deleteSupplier(Long id) {
        supplierRepository.deleteById(id);
    }
}
