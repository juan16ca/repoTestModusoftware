package com.modusoftware.test.dto;

import com.modusoftware.test.entity.Department;
import com.modusoftware.test.entity.Salary;
import com.modusoftware.test.entity.Title;
import lombok.Data;

import java.util.Date;

@Data
public class EmployeeDTO {

    private Long id;

    private Date birthDay;

    private String firstName;

    private String lastName;

    private char sex;

    private Date hireDay;

    private Title title;

    private Salary salary;

    private DepartmentDTO department;

}
