package com.example.TestApplication.Entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "group_details")

public class GroupEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "group_id")
    private long groupId;
    private String group_name;
    private String group_description;
    //foreign key with user ID
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name="created_by")
    private EmployeeEntity createdBy;
    //1 user can be in multiple groups
    //1 group will be having a unique list of user
    private Date created_at;

    // Members in this group
    @ManyToMany
    @JoinTable(
            name = "group_members",//join table using group_id,user_id
            joinColumns = @JoinColumn(name = "group_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    @JsonManagedReference
    private List<EmployeeEntity> members = new ArrayList<>();

    public List<EmployeeEntity> getMembers() {
        return members;
    }

    public void setMembers(List<EmployeeEntity> members) {
        this.members = members;
    }

    public Date getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Date created_at) {
        this.created_at = created_at;
    }

    public EmployeeEntity getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(EmployeeEntity createdBy) {
        this.createdBy = createdBy;
    }

    public String getGroup_description() {
        return group_description;
    }

    public void setGroup_description(String group_description) {
        this.group_description = group_description;
    }

    public String getGroup_name() {
        return group_name;
    }

    public void setGroup_name(String group_name) {
        this.group_name = group_name;
    }

    public long getGroup_id() {
        return groupId;
    }

    public void setGroup_id(long group_id) {
        this.groupId = group_id;
    }

}
