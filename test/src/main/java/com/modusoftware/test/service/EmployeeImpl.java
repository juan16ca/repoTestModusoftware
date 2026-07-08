package com.modusoftware.test.service;

import com.modusoftware.test.dto.DepartmentDTO;
import com.modusoftware.test.dto.EmployeeDTO;
import com.modusoftware.test.entity.Department;
import com.modusoftware.test.entity.Employee;
import com.modusoftware.test.entity.Title;
import com.modusoftware.test.repository.DepartmentRepository;
import com.modusoftware.test.repository.EmployeeRepository;
import com.modusoftware.test.repository.TitleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeImpl implements IEmployee {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private TitleRepository titleRepository;

    @Override
    public List<EmployeeDTO> findEmployeeByIdDepartment(Long idDepartment) {

        List<Employee> listEmployeesQuery = null;
        List<EmployeeDTO> listEmployees = new ArrayList<>();
        try {
            Optional<Department> department = departmentRepository.findById(idDepartment);

            if (department.isPresent()) {

                DepartmentDTO departmentDTO = new DepartmentDTO();
                departmentDTO.setId(department.get().getId());
                departmentDTO.setDepartmentName(department.get().getDepartmentName());
                ;
                listEmployeesQuery = employeeRepository.findEmployeesByDepartmentId(idDepartment);

                if (!listEmployeesQuery.isEmpty()) {

                    for (int i = 0; i < listEmployeesQuery.size(); i++) {

                        EmployeeDTO employeeDTO = new EmployeeDTO();
                        employeeDTO.setId(listEmployeesQuery.get(i).getId());
                        employeeDTO.setFirstName(listEmployeesQuery.get(i).getFirstName());
                        employeeDTO.setLastName(listEmployeesQuery.get(i).getLastName());
                        employeeDTO.setHireDay(listEmployeesQuery.get(i).getHireDay());
                        employeeDTO.setDepartment(departmentDTO);

                        listEmployees.add(employeeDTO);
                    }

                }
            }else{
                return null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return listEmployees;

    }

    @Override
    public List<EmployeeDTO> getEmployeesByNameTitleAndIdManager(String titleName, Long idManager) {

        Optional<Title> title= Optional.ofNullable(titleRepository.findTitleByTitleName(titleName));

        if(title.isPresent()){
            
        }

        return List.of();
    }
}
