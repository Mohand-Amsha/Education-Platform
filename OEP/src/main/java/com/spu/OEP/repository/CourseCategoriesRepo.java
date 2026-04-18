package com.spu.OEP.repository;

import com.spu.OEP.model.CourseCategories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseCategoriesRepo extends JpaRepository<CourseCategories,Long> {

//    @Query("update CourseCategories cc set cc.categoryTitle=:category where cc.course.courseId=:courseId")
//    CourseCategories updateByCourseCourseId(@Param("courseId") long courseId,@Param("category") String category);
}
