package com.example.studentmanagement.controller;

import com.example.studentmanagement.model.Staff;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.studentmanagement.service.StaffService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/staff")
@CrossOrigin(origins ="*")
public class StaffController {

    @Autowired
    private StaffService Service;

    @PostMapping
    public Staff createStaff(@RequestBody Staff staff){
        return Service.createstaff(staff);
    }

    @GetMapping
    public List<Staff> getStaff(){
        return Service.getAllStaff();
    }

    @GetMapping("/{id}")
    public Optional<Staff> getStaffById(@PathVariable String id){
        return Service.getStaffById(id);
    }
}