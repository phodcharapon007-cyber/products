package th.ac.utc.products.service;

import java.util.List;
import java.util.Optional;
import th.ac.utc.products.model.Employee;

public interface EmployeeService {
    List<Employee> findAll();
    Optional<Employee> findById(Long id);
}