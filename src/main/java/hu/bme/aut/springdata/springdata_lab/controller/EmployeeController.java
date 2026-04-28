package hu.bme.aut.springdata.springdata_lab.controller;

import hu.bme.aut.springdata.springdata_lab.dto.CreateEmployeeRequest;
import hu.bme.aut.springdata.springdata_lab.dto.CreateEmployeeResponse;
import hu.bme.aut.springdata.springdata_lab.dto.EmployeeDto;
import hu.bme.aut.springdata.springdata_lab.entity.Employee;
import hu.bme.aut.springdata.springdata_lab.mapper.EmployeeMapper;
import hu.bme.aut.springdata.springdata_lab.service.EmployeeService;
import jakarta.transaction.Transactional;
import org.hibernate.StaleObjectStateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    @Autowired
    EmployeeService employeeService;

    @Autowired
    EmployeeMapper employeeMapper;

    @GetMapping
    public List<Employee> findAll(){
        return employeeMapper.employeesToDtos(employeeService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDto> findById(@PathVariable Long id) {
        return ResponseEntity.of(employeeService.findById(id).map(employeeMapper::employeeToDto));
    }

    /*@PostMapping
    public EmployeeDto create(@RequestBody EmployeeDto employee) {
        return employeeMapper.employeeToDto(employeeService.persist(employeeMapper.dtoToEmployee(employee)));
    }*/
    @PostMapping
    public CreateEmployeeResponse create(@RequestBody CreateEmployeeRequest req) {
        return employeeService.persist(req);
    }

    @PutMapping
    public Employee update(@RequestBody Employee employee) {
        try {
            return employeeService.update(employee);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        } catch (StaleObjectStateException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        employeeService.remove(id);
    }

}
