package com.spu.OEP.repository;

import com.spu.OEP.model.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnrollmentRepo extends JpaRepository<Enrollment,Long> {
   List<Enrollment> findAllByStudentUserId(long userId);

    List<Enrollment> findAllByCourseCourseId(long courseId);
//    @Query(value ="select * from enrollment e group by e.enrollment_date" ,nativeQuery = true)
//    List<Enrollment> findGroupByDate();
}
