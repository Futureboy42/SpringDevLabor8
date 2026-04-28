package hu.bme.aut.springdata.springdata_lab.mapper;

import hu.bme.aut.springdata.springdata_lab.dto.EmployeeDto;
import hu.bme.aut.springdata.springdata_lab.entity.Employee;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    EmployeeDto employeeToDto(Employee employee);

    Employee dtoToEmployee(EmployeeDto employeeDto);

    List<Employee> employeesToDtos(List<Employee> employees);

}
