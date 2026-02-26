package org.example.app.repository.emeployee;

import org.example.app.entity.Employee;
import org.example.app.utils.CommonUtils;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

@Repository
@Qualifier("EmployeeRepository")
public class EmployeeRepositoryImpl implements EmployeeRepository{
    private final static Map<Long, Employee> EMPLOYEE_MAP = new HashMap<>();

    @Override
    public Employee create(Employee employee){
        Objects.requireNonNull(employee,"Parameter must not be null");
        var id = CommonUtils.generateId();
        employee.setId(id);
        EMPLOYEE_MAP.put(id, employee);
        return employee;
    }

    @Override
    public Optional<Map<Long,Employee>> getAll(){
        return Optional.of(EMPLOYEE_MAP);
    }

    @Override
    public Optional<Employee> getById(Long id){
        CommonUtils.validateId(id);
        return Optional.ofNullable(EMPLOYEE_MAP.get(id));
    }

    @Override
    public Employee update(Employee employee){
        Objects.requireNonNull(employee,"Employee must not be null");
        if(!employee.hasId()){
            throw new IllegalArgumentException("For update operation employee must have id");
        }
        Employee oldEmployee = EMPLOYEE_MAP.get(employee.getId());
        oldEmployee.setFirstName(employee.getFirstName());
        oldEmployee.setLastName(employee.getLastName());
        oldEmployee.setPosition(employee.getPosition());
        oldEmployee.setPhone(employee.getPhone());
        return oldEmployee;
    }

    @Override
    public boolean deleteById(final Long id) {
        CommonUtils.validateId(id);
        if (EMPLOYEE_MAP.containsKey(id)) {
            EMPLOYEE_MAP.remove(id);
            return true;
        }
        return false;
    }
}
