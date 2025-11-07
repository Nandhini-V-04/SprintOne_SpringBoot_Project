

package com.tnsif.PlacementManagement.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // ✅ 7 Variables
    private String name;
    private String department;
    private String email;
    private double cgpa;
    private String phoneNumber;
    private String address;
    private String placementStatus;

    // Default constructor
    public Student() {}

    // Parameterized constructor
    public Student(Integer id, String name, String department, String email, double cgpa,
                   String phoneNumber, String address, String placementStatus) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.email = email;
        this.cgpa = cgpa;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.placementStatus = placementStatus;
    }

    // Getters & Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public double getCgpa() { return cgpa; }
    public void setCgpa(double cgpa) { this.cgpa = cgpa; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPlacementStatus() { return placementStatus; }
    public void setPlacementStatus(String placementStatus) { this.placementStatus = placementStatus; }
}
