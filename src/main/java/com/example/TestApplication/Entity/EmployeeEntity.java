package com.example.TestApplication.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name="employee_details")
public class EmployeeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private String email;
    private String password;
    private String location;

    // Groups created by this user
    @OneToMany(mappedBy = "createdBy")
    private List<GroupEntity> createdGroups;

    // Groups this user belongs to (through join table)
    @ManyToMany(mappedBy = "members")
    @JsonBackReference
    private List<GroupEntity> groupsBelongTo;
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
    public  String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public  String getLocation(){
        return location;
    }
    public void setLocation(String location){
        this.location = location;
    }
}