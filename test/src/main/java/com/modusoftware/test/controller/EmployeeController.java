package com.modusoftware.test.controller;

import com.modusoftware.test.dto.EmployeeDTO;
import com.modusoftware.test.entity.Department;
import com.modusoftware.test.entity.Employee;
import com.modusoftware.test.service.IDepartment;
import com.modusoftware.test.service.IEmployee;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private IEmployee serviceEmployee;

    @Operation(
            description = "APi encargada de consultar la informacion de empleados por departamento"
    )
    @GetMapping("/{idDepartment}")
    public ResponseEntity<List<EmployeeDTO>> getEmployees(@PathVariable Long idDepartment) {

        List<EmployeeDTO> employeeDTO = serviceEmployee.findEmployeeByIdDepartment(idDepartment);

        if (employeeDTO != null) {
            return ResponseEntity.ok(employeeDTO);
        } else {
            return new ResponseEntity<>(null, HttpStatus.NO_CONTENT);
        }
    }

    @GetMapping()
    public ResponseEntity<List<EmployeeDTO>> getEmployeesByNameTitleAndIdManager(@RequestParam String nameTitle, @RequestParam String idManager) {

        return null;
    }

}
