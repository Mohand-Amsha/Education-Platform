package com.spu.OEP.repository;

import com.spu.OEP.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;


@Repository
public interface QuestionRepo extends JpaRepository<Question,Long> {

}
