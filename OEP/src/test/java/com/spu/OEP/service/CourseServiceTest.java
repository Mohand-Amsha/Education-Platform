package com.spu.OEP.service;

import com.spu.OEP.DTO.*;
import com.spu.OEP.model.*;
import com.spu.OEP.repository.CategoryRepo;
import com.spu.OEP.repository.CourseRepo;
import com.spu.OEP.repository.InstructorRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.sql.Time;
import java.util.*;

import static net.bytebuddy.matcher.ElementMatchers.any;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.when;
@SpringBootTest
public class CourseServiceTest {
    @Autowired
    CourseManagementService courseManagementService;

    @Test
    void testTheSuccessOfCreateCourseWithValidData() throws Exception {
        ArrayList<String> tools=new ArrayList<>();
        tools.add("Recorded videos");
        tools.add("Dive deep in the basic concepts");
        ArrayList<String> requierments=new ArrayList<>();
        requierments.add("English level B2");
        requierments.add("Basics of the USA local law");
        assertEquals("success",courseManagementService.createCourseService(PostCourseDTO.builder()
                .title("Basics of International Law")
                        .description("this course will give you an introduction of the international law, giving you the basics throw recorded sessions by an international law expert")
                        .level(CourseLevels.Beginner)
                        .category("International-Law")
                        .tools(tools)
                        .requirements(requierments)
                        .instructorId(1)
                .build()).getMessage());
    }
    @Test
    void testTheSuccessOfDeletePostedCourse() throws Exception {
        assertEquals(1,courseManagementService.deletePostedCourseService(202).size());
    }
    @Test
    void testTheSuccessOfUpdateCourse() throws Exception {
        ArrayList<String> tools=new ArrayList<>();
        tools.add("Recorded videos");
        tools.add("Dive deep in the basic concepts");
        ArrayList<String> requierments=new ArrayList<>();
        requierments.add("English level B2");
        requierments.add("Basics of the USA local law");
       String title=  courseManagementService.updateCourseService(UpdateCourseDTO.builder()
                .title("Basics International Law")
                .description("this course will give you an introduction of the international law, giving you the basics throw recorded sessions by an international law expert")
                .level(CourseLevels.Beginner.name())
                .category("International-Law")
                .tools(tools)
                .requirements(requierments)
                        .courseId(252)
                .build()).getTitle();
       assertEquals("Basics International Law",title);
    }
    @Test
    void testTheSuccessOfShowCourse(){
        assertEquals("success",courseManagementService.showCourseService(252).getRequestMessage());
    }
    @Test
    void testTheSuccessOfCreateChapter(){
        ArrayList<String>goals=new ArrayList<>();
        goals.add("goal1");
        goals.add("goal2");
        Time duration=new Time(2);
        assertEquals("success",courseManagementService.createChapterService(CreateChapterDTO.builder().courseId(1).title("introduction").goals(goals)
                .description("description of the intro.").duration(duration).build()));
    }
    @Test
    void testTheSuccessOfDeleteCourseChapter() throws Exception {
        assertEquals("success",courseManagementService.deleteChapterService(102));

    }
    @Test
   void testTheSuccessOfEditCourseChapter() throws Exception {
        ArrayList<String>goals=new ArrayList<>();
        goals.add("understand the flow of course");
        goals.add("gadge  on simple case");
        assertEquals("success",courseManagementService.editChapterService(EditChapterDTO.builder().chapterId(152).title("introduction").goals(goals)
                .description("learn the Basics of law.").goals(goals).build()).getMessage());
   }
   @Test
   void testTheSuccessOfLisChapters(){
        assertEquals(2,courseManagementService.listChaptersService(1).size());
   }
   @Test
   void testTheSuccessOfGetChapterBy(){
        assertEquals("success",courseManagementService.getChapterService(152).getMessage());
   }

}