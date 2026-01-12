package com.example.demodevika.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
public class Attendence {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long attendanceId;

    private Long employeeId;

    private LocalDate attendanceDate;

    private LocalTime punchIn;

    private LocalTime punchOut;

    private String status;
    private boolean deleted = false;

    

	public Long getAttendanceId() {
		return attendanceId;
	}

	public void setAttendanceId(Long attendanceId) {
		this.attendanceId = attendanceId;
	}

	public Long getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(Long employeeId) {
		this.employeeId = employeeId;
	}

	public LocalDate getAttendanceDate() {
		return attendanceDate;
	}

	public void setAttendanceDate(LocalDate attendanceDate) {
		this.attendanceDate = attendanceDate;
	}

	public LocalTime getPunchIn() {
		return punchIn;
	}

	public void setPunchIn(LocalTime punchIn) {
		this.punchIn = punchIn;
	}

	public LocalTime getPunchOut() {
		return punchOut;
	}

	public void setPunchOut(LocalTime punchOut) {
		this.punchOut = punchOut;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
    
	public Attendence() {
    }

    // Your existing constructor
    public Attendence(Long attendanceId, Long employeeId, LocalDate attendanceDate,
                      LocalTime punchIn, LocalTime punchOut, String status) {
        this.attendanceId = attendanceId;
        this.employeeId = employeeId;
        this.attendanceDate = attendanceDate;
        this.punchIn = punchIn;
        this.punchOut = punchOut;
        this.status = status;
    }
	
}
