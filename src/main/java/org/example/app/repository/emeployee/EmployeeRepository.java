package org.example.app.repository.emeployee;

import org.example.app.entity.Employee;
import org.example.app.repository.BaseRepository;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends BaseRepository<Long, Employee> {
    Employee create(Employee entity);
    Optional<Map<Long,Employee>> getAll();
    Optional<Employee> getById(Long id);
    Employee update(Employee entity);
    boolean deleteById(Long id);
}
