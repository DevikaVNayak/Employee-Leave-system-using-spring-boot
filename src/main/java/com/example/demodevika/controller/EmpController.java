package com.example.demodevika.controller;

import com.example.demodevika.entity.Employee;
import com.example.demodevika.exception.EmployeeNotFoundException;
import com.example.demodevika.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EmpController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/employees")
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeService.createEmp(employee);
    }

    @PostMapping("/all")
    public List<Employee> insertAll(@RequestBody List<Employee> emp) {
        return employeeService.insertAll(emp);
    }

    @GetMapping("/{id}")
    public Employee getDetail(@PathVariable Long id) {
        ResponseEntity<?> response = employeeService.getDetail(id);

        if (response.getStatusCode() == HttpStatus.FOUND) {
            return (Employee) response.getBody();
        } else if (response.getStatusCode() == HttpStatus.NOT_FOUND) {
            throw new EmployeeNotFoundException(id);
        } else {
            throw new RuntimeException(response.getBody().toString());
        }
    }

    @GetMapping("/gall")
    public Object getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Object empPage = employeeService.getAll(page, size);

        // if no data returned, throw exception
        if (empPage == null || (empPage instanceof List && ((List<?>) empPage).isEmpty())) {
            throw new EmployeeNotFoundException(-1L);
        }

        return empPage;
    }

    @DeleteMapping("/{id}")
    public String deleteMyId(@PathVariable Long id) {
        Object response = employeeService.deleteMyId(id);

        if (response == null || response.toString().toLowerCase().contains("not found")) {
            throw new EmployeeNotFoundException(id);
        }

        return response.toString();
    }
}































//package com.example.demodevika.controller;
//
//import com.example.demodevika.entity.Employee;
//import com.example.demodevika.service.EmployeeService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api")
//public class EmpController {
//
//    @Autowired
//    private EmployeeService employeeService;
//
//    @PostMapping ("/employees")
//    public Employee createEmployee(@RequestBody  Employee employee) {
//        return employeeService.createEmp(employee);
//    }
//
//    @PostMapping("/all")
//    public List<Employee> insertAll(@RequestBody List<Employee> emp) {
//        return employeeService.insertAll(emp);
//    }
//
////    @GetMapping("/{id}")
////    public ResponseEntity<?> getDetail(@PathVariable Long id) {
////        return employeeService.getDetail(id);
////    }
//@GetMapping("/gall")
//public ResponseEntity<?> getAll(
//        @RequestParam(defaultValue = "0") int page,
//        @RequestParam(defaultValue = "5") int size
//) {
//    return employeeService.getAll(page, size);
//}
//
////    @GetMapping("/gall")
////    public ResponseEntity<?>getAll(){
////        return employeeService.getAll();
////    }
// @DeleteMapping("/{id}")
//    public ResponseEntity<?> deleteMyId(@PathVariable Long id){
//        return  employeeService.deleteMyId(id);
// }
//
//
//
//}
