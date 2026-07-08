package com.modusoftware.test.repository;

import com.modusoftware.test.entity.Department;
import com.modusoftware.test.entity.Employee;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends CrudRepository<Department, Long> {

}
