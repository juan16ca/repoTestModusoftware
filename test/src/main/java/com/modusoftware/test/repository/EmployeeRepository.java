package com.modusoftware.test.repository;

import com.modusoftware.test.dto.EmployeeDTO;
import com.modusoftware.test.entity.Employee;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends CrudRepository<Employee, Long> {

    public List<Employee> findEmployeesByDepartmentId(Long idDeparment);

}
