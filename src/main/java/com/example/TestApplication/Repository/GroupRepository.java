package com.example.TestApplication.Repository;

import com.example.TestApplication.Entity.GroupEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GroupRepository extends JpaRepository<GroupEntity, Long> {
    GroupEntity findByGroupId(long group_id);
}
