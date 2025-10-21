package com.example.TestApplication.DTO;

import lombok.Data;

import java.util.Date;
import java.util.List;

public class GroupDTO {
    private String group_name;

    private String group_description;
    private String name;

    //    private String group_created_by;

    public String getUser_name() {
        return name;
    }

    public void setUser_name(String user_name) {
        this.name = user_name;
    }


    public String getGroup_name() {
        return group_name;
    }

    public void setGroup_name(String group_name) {
        this.group_name = group_name;
    }

    public String getGroup_description() {
        return group_description;
    }

    public void setGroup_description(String group_description) {
        this.group_description = group_description;
    }

//    public String getGroup_created_by() {
//        return group_created_by;
//    }
//
//    public void setGroup_created_by(String group_created_by) {
//        this.group_created_by = group_created_by;
//    }
}
