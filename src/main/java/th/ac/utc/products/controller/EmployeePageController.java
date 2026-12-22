package th.ac.utc.products.controller;

import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import th.ac.utc.products.model.Employee;
import th.ac.utc.products.service.EmployeeService;

@Controller
@RequestMapping("/employee")
@RequiredArgsConstructor
public class EmployeePageController {

    private final EmployeeService employeeService;


    @GetMapping
    public String list(Model model) {
        model.addAttribute("title", "รายชื่อพนักงาน");
        model.addAttribute("employees", employeeService.findAll());
        return "employee";
    }


    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Optional<Employee> employee = employeeService.findById(id);

        if (employee.isEmpty()) {
            model.addAttribute("id", id);
            return "not-found";
        }

        model.addAttribute("employee", employee.get());
        return "employee-detail";
    }
}