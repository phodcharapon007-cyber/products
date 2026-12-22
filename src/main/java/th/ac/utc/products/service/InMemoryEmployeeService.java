package th.ac.utc.products.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import th.ac.utc.products.model.Employee;

@Service
public class InMemoryEmployeeService implements EmployeeService {

    private final List<Employee> employees = new ArrayList<>();

    public InMemoryEmployeeService() {
        employees.add(new Employee(1L, "สมชาย ใจดี", "ผู้จัดการร้าน", 35000.0));
        employees.add(new Employee(2L, "สมหญิง รักงาน", "พนักงานขาย", 18000.0));
        employees.add(new Employee(3L, "สมศักดิ์ ขยันยิ่ง", "แคชเชียร์", 16500.0));
    }

    @Override
    public List<Employee> findAll() {
        return employees;
    }

    @Override
    public Optional<Employee> findById(Long id) {
        return employees.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst();
    }
}