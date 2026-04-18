package com.spu.OEP.repository;

import com.spu.OEP.model.CourseRequirements;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRequirementsRepo extends JpaRepository<CourseRequirements,Long> {
    @Transactional
    @Modifying
    @Query("update CourseRequirements cr set cr.requirements=:requirements where cr.course.courseId=:courseId")
    void updateByCourseCourseId(@Param("courseId") long courseId,@Param("requirements") List<String> requirements);

    CourseRequirements findByCourseCourseId(long courseId);
}
