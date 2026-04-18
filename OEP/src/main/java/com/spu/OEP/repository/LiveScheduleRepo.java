package com.spu.OEP.repository;

import com.spu.OEP.DTO.CreateScheduleResponse;
import com.spu.OEP.model.LiveSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LiveScheduleRepo extends JpaRepository<LiveSchedule,Long> {

    List<LiveSchedule> findAllByInstructorUserId(long userId);
}
