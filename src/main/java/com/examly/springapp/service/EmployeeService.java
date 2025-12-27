package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Employee;

public interface EmployeeService {

    Employee create(Employee employee);

    Employee getById(Long id);

    List<Employee> getAll();
}
