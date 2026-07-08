package com.modusoftware.test.controller;

import com.modusoftware.test.entity.Department;
import com.modusoftware.test.service.IDepartment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    @Autowired
    private IDepartment serviceDepartment;

    @PostMapping
    public Department createDepartment(@RequestBody Department department) {
        return serviceDepartment.createDepartment(department);
    }
}
