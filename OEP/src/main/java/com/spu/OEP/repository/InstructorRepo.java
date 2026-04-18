package com.spu.OEP.repository;

import com.spu.OEP.model.Instructor;

import java.util.Optional;

public interface InstructorRepo extends UserRepo{
    Instructor findByUserId(long instructorUserId);
}
