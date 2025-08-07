package kc.biswal.springboot_backend.controller;

import kc.biswal.springboot_backend.exception.ResponseNotFoundException;
import kc.biswal.springboot_backend.model.Employee;
import kc.biswal.springboot_backend.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {
    @Autowired
    private EmployeeRepo employeeRepo;
   @GetMapping
    public List<Employee>getAllEmployees(){
        return employeeRepo.findAll();
    }
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee){
       return employeeRepo.save(employee);
    }
    @GetMapping("{id}")
    public ResponseEntity<Employee>getEmployeeById(@PathVariable long id){
       Employee employee=employeeRepo.findById(id)
               .orElseThrow(() -> new ResponseNotFoundException("Employee not exist"));
       return ResponseEntity.ok(employee);

    }
    @PutMapping("{id}")
    public ResponseEntity<Employee>updateEmployee(@PathVariable long id,@RequestBody Employee employeeDetails){
       Employee updateEmployee=employeeRepo.findById(id)
               .orElseThrow(()->new ResponseNotFoundException("Employee not exist"));
       updateEmployee.setFirstName(employeeDetails.getFirstName());
       updateEmployee.setLastName(employeeDetails.getLastName());
       updateEmployee.setEmailId(employeeDetails.getEmailId());
       employeeRepo.save(updateEmployee);
       return ResponseEntity.ok(updateEmployee);

    }
    @DeleteMapping("{id}")
    public ResponseEntity<HttpStatus>deletEmployee(@PathVariable long id){
       Employee employee=employeeRepo.findById(id)
               .orElseThrow(()->new ResponseNotFoundException("Employee not exist"));
          employeeRepo.delete(employee);
          return  new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }




}
