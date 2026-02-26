package org.example.app.services.employee;


import org.example.app.entity.Employee;
import org.example.app.repository.emeployee.EmployeeRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;

@Service("EmployeeService")
public class EmployeeServiceImpl implements EmployeeService{
    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(@Qualifier("EmployeeRepository") EmployeeRepository employeeRepository){
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Employee create(Employee employee){
        return employeeRepository.create(employee);
    }

    @Override
    public Map<Long,Employee> getAll(){
        Optional<Map<Long,Employee>> optional = employeeRepository.getAll();
        return optional.orElse(null);
    }

    @Override
    public Employee getById(Long id){
        Optional<Employee> optional = employeeRepository.getById(id);
        return optional.orElse(null);
    }

    @Override
    public Employee update(final Employee employee) {
        if (employeeRepository.getById(employee.getId()).isEmpty()) {
            return null;
        } else {
            return employeeRepository.update(employee);
        }
    }

    @Override
    public boolean deleteById(final Long id) {
        if (employeeRepository.getById(id).isEmpty()) {
            return false;
        } else {
            employeeRepository.deleteById(id);
            return true;
        }
    }
}
