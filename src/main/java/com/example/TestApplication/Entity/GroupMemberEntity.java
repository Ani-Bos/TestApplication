package com.example.TestApplication.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

public class GroupMemberEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long group_member_id;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "group_id",referencedColumnName = "group_id")
    private GroupEntity group;
    @ManyToMany(cascade = CascadeType.ALL)
    @JoinColumn(name="user_id",referencedColumnName = "id")
    private EmployeeEntity user;

    public EmployeeEntity getUser() {
        return user;
    }

    public void setUser(EmployeeEntity user) {
        this.user = user;
    }

    public GroupEntity getGroup() {
        return group;
    }

    public void setGroup(GroupEntity group) {
        this.group = group;
    }

    public long getGroup_member_id() {
        return group_member_id;
    }

    public void setGroup_member_id(long group_member_id) {
        this.group_member_id = group_member_id;
    }

}
