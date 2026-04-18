package com.spu.OEP.repository;

import com.spu.OEP.model.Followers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FollowersRepo extends JpaRepository<Followers,Long> {
    Followers findByInstructorUserId(long instructorId);

    List<Followers> findAllByInstructorUserId(long instructorId);
}
