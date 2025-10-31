package com.projectLGCNS.demo.repository;

import com.projectLGCNS.demo.ENTITY.UserInfoReqEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends CrudRepository<UserInfoReqEntity, String> {
}
