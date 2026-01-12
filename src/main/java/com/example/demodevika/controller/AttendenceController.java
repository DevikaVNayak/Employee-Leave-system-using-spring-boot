package com.example.demodevika.controller;

import com.example.demodevika.entity.Attendence;
import com.example.demodevika.entity.Employee;
import com.example.demodevika.service.AttendenceService;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AttendenceController {
	@Autowired 
	private AttendenceService Atservice;
	
	@PostMapping("/attendence")
	public Attendence createAttendence(@RequestBody Attendence attendence) {
		return Atservice.createAttendence(attendence);
	}
	@PostMapping("/all")
	public List<Attendence> createAll(@RequestBody List<Attendence>attendence){
		return Atservice.createAll(attendence);
	}
	
	@GetMapping("/{id}")
    public ResponseEntity<?> getDetails(@PathVariable("id") Long id) {
        return Atservice.getDetails(id);
    }
	@GetMapping("/gall")
	public ResponseEntity<?>getAll(){
		return Atservice.getAll();
	}
	@DeleteMapping("/{id}")
	public Attendence deleteAttendence(@PathVariable Long id) {
		return Atservice.deleteAttendence(id);
	}
	@GetMapping("/deleted")
	public List<Attendence> getDeleted() {
	    return Atservice.getDeletedAttendence();
	}

	@GetMapping("/all")
	public List<Attendence> getAlll() {
	    return Atservice.getAllAttendence();
	}

}
