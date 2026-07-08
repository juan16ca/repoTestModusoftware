package com.modusoftware.test.service;

import com.modusoftware.test.dto.EmployeeDTO;
import com.modusoftware.test.entity.Employee;

import java.util.List;

public interface IEmployee {

    public List<EmployeeDTO> findEmployeeByIdDepartment(Long idDepartment);

    public List<EmployeeDTO> getEmployeesByNameTitleAndIdManager(String titleName, Long idManager);

}
