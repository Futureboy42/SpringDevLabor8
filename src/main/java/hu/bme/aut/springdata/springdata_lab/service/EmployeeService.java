package hu.bme.aut.springdata.springdata_lab.service;

import hu.bme.aut.springdata.springdata_lab.repository.EmployeeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Transactional
    public void promoteById(Long id) {
        employeeRepository.promoteSalaryById(id);
        employeeRepository.promoteJobTitle(id);
    }
}
