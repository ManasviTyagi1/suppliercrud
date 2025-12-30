package com.example.suppliercrud;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/suppliers")
public class SupplierController {

    private List<Supplier> suppliers = new ArrayList<>();
    private long idCounter = 1;

    // CREATE
    @PostMapping
    public Supplier addSupplier(@RequestBody Supplier supplier) {
        supplier.setId(idCounter++);
        suppliers.add(supplier);
        return supplier;
    }

    // READ
    @GetMapping
    public List<Supplier> getAllSuppliers() {
        return suppliers;
    }

    // UPDATE
    @PutMapping("/{id}")
    public Supplier updateSupplier(@PathVariable long id,
                                   @RequestBody Supplier updatedSupplier) {

        for (Supplier s : suppliers) {
            if (s.getId() == id) {
                s.setSupplierName(updatedSupplier.getSupplierName());
                s.setContactDetails(updatedSupplier.getContactDetails());
                return s;
            }
        }
        return null;
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteSupplier(@PathVariable long id) {
        suppliers.removeIf(s -> s.getId() == id);
        return "Supplier deleted successfully";
    }
}
