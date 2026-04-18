package com.spu.OEP.repository;

import com.spu.OEP.model.CourseTools;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseToolsRepo extends JpaRepository<CourseTools,Long> {
    @Transactional
    @Modifying
    @Query("update CourseTools ct set ct.tools=:tools where ct.course.courseId=:courseId")
    void updateByCourseCourseId(@Param("courseId") long courseId,@Param("tools") List<String> tools);

    CourseTools findByCourseCourseId(long courseId);
}
