package com.example.TestApplication.Controller;

import com.example.TestApplication.DTO.EmployeeDTO;
import com.example.TestApplication.Entity.EmployeeEntity;
import com.example.TestApplication.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class Employeecontroler   {
    @Autowired
    private EmployeeRepository employeerepository;
    @PostMapping("/add")
    public ResponseEntity<?> addEmployee(@RequestBody EmployeeDTO employee){
        try{
            //converting DTO to entity
            EmployeeEntity employee1 = new EmployeeEntity();
            employee1.setName(employee.getName());
            employee1.setEmail(employee.getEmail());
            employee1.setLocation(employee.getLocation());
            employeerepository.save(employee1);
            return new ResponseEntity<>(employee1,HttpStatus.CREATED);
        }
        catch(Exception e){
            return new ResponseEntity(e.getMessage(),HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/fetch")
    public ResponseEntity<?> getAllEmployeeDetails(){
      try{
          List<?>emp1 = employeerepository.findAll();
         return new ResponseEntity(emp1,HttpStatus.CREATED);
      }
      catch(Exception e){
          return new ResponseEntity(e.getMessage(), HttpStatus.NOT_FOUND);
      }
    }
    @GetMapping("/fetchEmployee/{empID}")
    public ResponseEntity<?> fetchEmployeeID(@PathVariable("empID") long empID){
        try{
            EmployeeEntity emp1 = employeerepository.findEmployeeById(empID);
            return new ResponseEntity(emp1,HttpStatus.CREATED);
        }
        catch(Exception e){
            return new ResponseEntity(e.getMessage(),HttpStatus.NOT_FOUND);
        }
    }
    @PutMapping("/updateEmployee/{empID}")
    public ResponseEntity<?>UpdateEmployee(@PathVariable("empID") long empID, @RequestBody EmployeeDTO employee){
        try{
            EmployeeEntity emp1 = employeerepository.findEmployeeById(empID);
            if(!employeerepository.existsById(empID)){
                return new ResponseEntity("Employee with this ID doesn't exist",HttpStatus.NOT_FOUND);
            }
            emp1.setName(employee.getName());
            emp1.setEmail(employee.getEmail());
            emp1.setLocation(employee.getLocation());
            employeerepository.save(emp1);
            return new ResponseEntity(emp1,HttpStatus.CREATED);
        }
        catch(Exception e){
            return new ResponseEntity(e.getMessage(),HttpStatus.NOT_FOUND);
        }
    }
    @DeleteMapping("/deleteEmployee/{empID}")
    public ResponseEntity<?>deleteEmplyee(@PathVariable("empID") long empID){
        try{
            if (!employeerepository.existsById(empID)) {
                return new ResponseEntity("Employee not found", HttpStatus.NOT_FOUND);
            }
            employeerepository.deleteById(empID);
            return new ResponseEntity<>("Employee deleted successfully", HttpStatus.NO_CONTENT);
        }
        catch(Exception e){
            return new ResponseEntity(e.getMessage(),HttpStatus.NOT_FOUND);
        }
    }
}
