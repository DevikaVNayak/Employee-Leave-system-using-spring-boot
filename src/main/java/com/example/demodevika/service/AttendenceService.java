package com.example.demodevika.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demodevika.entity.Attendence;
import com.example.demodevika.entity.Employee;
import com.example.demodevika.repository.AttendenceRepo;

@Service
public class AttendenceService {

    private final AttendenceRepo attendenceRepo;

    // ✅ Constructor Injection
    public AttendenceService(AttendenceRepo attendenceRepo) {
        this.attendenceRepo = attendenceRepo;
    }

    public Attendence createAttendence(Attendence attendence) {
        return attendenceRepo.save(attendence);
    }

	public ResponseEntity<?> getDetails(Long id) {
		try {
            Optional<Attendence> att = attendenceRepo.findById(id);
            if (att.isPresent()) {
                return new ResponseEntity<>(att.get(), HttpStatus.FOUND);
            } else {
                return new ResponseEntity<>("Employee not found"+id, HttpStatus.NOT_FOUND);
            }

        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
	}

	public List<Attendence> createAll(List<Attendence> attendence) {
		// TODO Auto-generated method stub
		return attendenceRepo.saveAll(attendence);
	}

	public ResponseEntity<?> getAll() {
	    try {
	        List<Attendence>att=attendenceRepo.findAll();
	        return new ResponseEntity<>(att, HttpStatus.OK);
	    } catch (Exception e) {
	        return new ResponseEntity<>("Error while fetching employees", HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	}

	public Attendence deleteAttendence(Long id) {
	    try {
	        Optional<Attendence> att = attendenceRepo.findById(id);

	        if (att.isPresent()) {
	            attendenceRepo.deleteById(id);
	            return att.get();   // return deleted record
	        } else {
	            return null;        // id not found
	        }

	    } catch (Exception e) {
	        System.out.println(id + " id not present");
	        return null;            // ✅ REQUIRED
	    }
	}
	// View only deleted records
	public List<Attendence> getDeletedAttendence() {
	    return attendenceRepo.findByDeletedTrue();
	}

	// View all records (including deleted)
	public List<Attendence> getAllAttendence() {
	    return attendenceRepo.findAll();
	}


}
