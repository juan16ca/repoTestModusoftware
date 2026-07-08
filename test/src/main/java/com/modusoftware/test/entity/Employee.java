package com.modusoftware.test.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Data
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Date birthDay;

    private String firstName;

    private String lastName;

    private String sex;

    private Date hireDay;

    private String title;

    private int salary;

    private int departmentId;

    private int salaryId;

    private int titleId;

}
