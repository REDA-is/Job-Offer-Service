// controller/CompanyController.java
package com.jobstudent.demo.controller;

import com.jobstudent.demo.DTOS.CompanyDto;
import com.jobstudent.demo.services.CompanyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/companies")
public class CompanyController {

    private final CompanyService service;

    public CompanyController(CompanyService service) {
        this.service = service;
    }

    // Create (name = PK, ne peut pas changer ensuite)
    @PostMapping
    public CompanyDto create(@RequestBody CompanyDto dto) {
        return service.create(dto);
    }

    // List
    @GetMapping
    public List<CompanyDto> list() {
        return service.list();
    }

    // Get by name
    @GetMapping("/{name}")
    public CompanyDto get(@PathVariable String name) {
        return service.get(name);
    }

    // Update address only (PK = name, on ne change pas le name)
    public static record UpdateAddressRequest(String address) {}
    @PatchMapping("/{name}/address")
    public CompanyDto updateAddress(@PathVariable String name, @RequestBody UpdateAddressRequest body) {
        return service.updateAddress(name, body.address());
    }

    // Delete
    @DeleteMapping("/{name}")
    public void delete(@PathVariable String name) {
        service.delete(name);
    }
}
