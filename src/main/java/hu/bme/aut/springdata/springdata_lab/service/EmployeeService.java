package hu.bme.aut.springdata.springdata_lab.service;

import hu.bme.aut.springdata.springdata_lab.dto.CreateEmployeeRequest;
import hu.bme.aut.springdata.springdata_lab.dto.CreateEmployeeResponse;
import hu.bme.aut.springdata.springdata_lab.entity.Employee;
import hu.bme.aut.springdata.springdata_lab.repository.EmployeeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Transactional
    public void promoteById(Long id) {
        employeeRepository.promoteSalaryById(id);
        employeeRepository.promoteJobTitle(id);
    }

    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }
    public Optional<Employee> findById(long id) {
        return employeeRepository.findById(id);
    }

    /*public Employee persist(Employee employee) {
        employee.setId(null);
        return employeeRepository.save(employee);
    }*/
    public CreateEmployeeResponse persist(CreateEmployeeRequest req) {
        var entity = new Employee(null, req.getName(),
                req.getJob(), req.getSalary(),
                req.getTaxId(), req.getWorkStart());

        var saved = employeeRepository.save(entity);

        var resp = new CreateEmployeeResponse(saved.getId(),
                saved.getName(), saved.getJob(),
                entity.getSalary(), saved.getTaxId(),
                saved.getWorkStart());

        return resp;
    }


    public Employee update(Employee employee) {
        if (employee.getId() == null)
            throw new IllegalStateException("Employee id is missing.");
        return employeeRepository.save(employee);
    }
    public void remove(Long id) {
        employeeRepository.deleteById(id);
    }
}
