package com.example.TestApplication.Controller;

import com.example.TestApplication.DTO.AddMemberDTO;
import com.example.TestApplication.DTO.GroupDTO;
import com.example.TestApplication.Entity.EmployeeEntity;
import com.example.TestApplication.Entity.GroupEntity;
import com.example.TestApplication.Repository.EmployeeRepository;
import com.example.TestApplication.Repository.GroupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.auditing.CurrentDateTimeProvider;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/group/v1")
public class GroupController {
    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private GroupRepository groupRepository;
    @PostMapping("/addgroup")
    public ResponseEntity<?> createGroup(@RequestBody GroupDTO groupDTO ){
        try{
            //logic yeh hai group with name,description,created by
            //converting entity to dto
            GroupEntity grp1 = new GroupEntity();
            grp1.setGroup_name(groupDTO.getGroup_name());
            grp1.setGroup_description(groupDTO.getGroup_description());
            grp1.setCreated_at(new Date());
            //you have to fetch userid to get user name creAted by
            groupRepository.save(grp1);
            return new ResponseEntity(grp1,HttpStatus.CREATED);
        }
        catch(Exception e){
            return new ResponseEntity(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping("/fetch/{groupId}")
    public ResponseEntity<?>fetchGroupDetails(@PathVariable("groupId") long groupId){
        try{
            GroupEntity grp1 = groupRepository.findByGroupId(groupId);
            if(!groupRepository.existsById(groupId)){
                return  new ResponseEntity("Group doesn't exist for this ID",HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity(grp1,HttpStatus.CREATED);
        }
        catch(Exception e){
            return new ResponseEntity(e.getMessage(),HttpStatus.NOT_FOUND);
        }
    }
   @PostMapping("/{grpID}/addMember")
    public ResponseEntity<?> addGroupMembers(@PathVariable("grpID") long grpID , @RequestBody AddMemberDTO addMemberDTO){
        try{
            //if by this name user is registered then we should be able to add their name in group entity dto
            if(!groupRepository.existsById(grpID)){
                return new ResponseEntity("No group exist",HttpStatus.NOT_FOUND);
            }
            EmployeeEntity emp1 = employeeRepository.findEmployeeByName(addMemberDTO.getName());
            System.out.println(addMemberDTO.getName());
            System.out.println(emp1.getId());
            System.out.println(emp1.getId());
            long id = emp1.getId();
            if(!employeeRepository.existsById(id)){
                return new ResponseEntity("user not found with this name",HttpStatus.NOT_FOUND);
            }
            //also might be existing user added already so instead of new list
            //use existing list
            GroupEntity grp1 = groupRepository.findByGroupId(grpID);
            List<EmployeeEntity> member = grp1.getMembers();
            member.add(emp1);
            grp1.setMembers(member);
            groupRepository.save(grp1);
            return new ResponseEntity(grp1,HttpStatus.CREATED);
        }
        catch(Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
        }
   }

   @PutMapping("/edit/{grpID}")
    public ResponseEntity<?>EditGroupInfo(@PathVariable("grpID") long grpID , @RequestBody GroupDTO groupDTO){
        try{
             if(!groupRepository.existsById(grpID)){
                 return new ResponseEntity("No group found with this id", HttpStatus.NOT_FOUND);
             }
             GroupEntity grp1 = new GroupEntity();
             grp1.setGroup_name(groupDTO.getGroup_name());
             grp1.setGroup_description(groupDTO.getGroup_description());
             groupRepository.save(grp1);
             return  new ResponseEntity(grp1,HttpStatus.CREATED);
        }
        catch (Exception e){
            return new ResponseEntity(e.getMessage(),HttpStatus.NOT_FOUND);
        }
   }

}
