package com.spu.OEP.repository;

import com.spu.OEP.model.User;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Optional;

@Repository
public interface StudentRepo extends UserRepo{
    Optional<User> findByUserId(long userId);
}
