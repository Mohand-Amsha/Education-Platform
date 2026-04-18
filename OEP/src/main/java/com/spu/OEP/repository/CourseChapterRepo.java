package com.spu.OEP.repository;

import com.spu.OEP.model.CourseChapter;
import com.spu.OEP.model.ChapterSession;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

@Repository
public interface CourseChapterRepo extends JpaRepository<CourseChapter,Long> {
    ArrayList<CourseChapter> findByCourseCourseId(long courseId);
    @Transactional
    @Modifying
    @Query("update CourseChapter c set c.title=:title,c.description=:description,c.goals=:goals, c.duration=:duration where c.chapterId=:chapterId")
    void updateByChapterId(@Param("chapterId") long chapterId, @Param("title") String title,
                           @Param("description") String description, @Param("duration") Time duration, @Param("goals") ArrayList<String> goals);

    List<CourseChapter> findAllByCourseCourseId(long courseId);
    @Transactional
    @Modifying
    @Query("update CourseChapter cc set cc.chapterSession=:chapterSession where cc.chapterId=:chapterId")
    void UpdateByChapterId(@Param("chapterId") long chapterId,@Param("chapterSession") ChapterSession chapterSession);
    @Transactional
    @Modifying
    @Query("update CourseChapter c set c.coverPublicId=:publicId,c.coverUrl=:url where c.chapterId=:chapterId")
    void updateById(@Param("chapterId") long chapterId,@Param("publicId") String publicId,@Param("url") String url);
     @Transactional
     @Modifying
     @Query(value = "update course_chapter c set c.quiz_quiz_id=:quizId where c.chapter_id=:chapterId",nativeQuery = true)
    void updateQuizById(@Param("chapterId") long chapterId,@Param("quizId") long quiz);

    CourseChapter findByQuizQuizId(long quizId);
}
