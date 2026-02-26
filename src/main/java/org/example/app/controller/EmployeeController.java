package org.example.app.controller;

import org.example.app.entity.Employee;
import org.example.app.services.employee.EmployeeService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

@Controller("EmployeeController")
public class EmployeeController{
    private EmployeeService employeeService;

    public EmployeeController(@Qualifier("EmployeeService") EmployeeService employeeService){
        this.employeeService=employeeService;
    }

    public String create(Employee employee){
        return employeeService.create(employee).toString();
    }

    public String getAll(){
        Map<Long,Employee> map = employeeService.getAll();
        if (!map.isEmpty()) {
            AtomicInteger count = new AtomicInteger(0);
            StringBuilder sb = new StringBuilder();
            map.forEach((id, user) ->
                    sb.append("%d) id=%d %s%n"
                            .formatted(
                                    count.incrementAndGet(),
                                    id, user.toString()))
            );
            return sb.toString();
        } else return "No data";
    }

    public String getById(Long id) {
        Employee employee = employeeService.getById(id);
        return (employee != null)
                ? employee.toString()
                : "employee with id %d has been not found!".formatted(id);
    }

    public String update(Employee employee) {
        Employee updatedEmployee = employeeService.update(employee);
        return (updatedEmployee != null) ? updatedEmployee.toString() : "No data!";
    }

    public String deleteById(Long id) {
        return (employeeService.deleteById(id))
                ? "Employee with id %d has been deleted.".formatted(id)
                : "Employee with id %d has been not found!".formatted(id);
    }
}
