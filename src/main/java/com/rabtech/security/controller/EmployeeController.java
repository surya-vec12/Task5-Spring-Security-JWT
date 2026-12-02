package com.rabtech.security.controller;
import com.rabtech.security.entity.Employee;
import com.rabtech.security.repository.EmployeeRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/employees")
public class EmployeeController {
 private final EmployeeRepository repo;
 public EmployeeController(EmployeeRepository repo){this.repo=repo;}
 @GetMapping public List<Employee> all(){return repo.findAll();}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Employee add(@Valid @RequestBody Employee e){return repo.save(e);}
 @PutMapping("/{id}") public Employee update(@PathVariable Long id,@Valid @RequestBody Employee e){
  Employee old=repo.findById(id).orElseThrow(()->new IllegalArgumentException("Employee not found"));
  old.setName(e.getName());old.setEmail(e.getEmail());old.setSalary(e.getSalary());return repo.save(old);
 }
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){repo.deleteById(id);}
}
