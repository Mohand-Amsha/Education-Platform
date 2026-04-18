package com.spu.OEP.controller;

import com.spu.OEP.DTO.PaymentDTO;
import com.spu.OEP.DTO.SearchDTO;
import com.spu.OEP.service.StudentServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("student/api")
public class StudentDashboard {
    @Autowired
    StudentServices studentServices;
    @GetMapping("get/categories")
    public ResponseEntity<?>getCategoriesController(){
        return ResponseEntity.ok(studentServices.getCategoriesService());
    }
    @GetMapping("list/courses/{categoryId}")
    public ResponseEntity<?>lisCoursesByCategoryController(@PathVariable("categoryId")long categoryId){
        return categoryId<=0? ResponseEntity.status(HttpStatus.BAD_REQUEST).body("invalid category id")
                : ResponseEntity.ok(studentServices.listCoursesByCategoriesService(categoryId));
    }
    @PostMapping("bookmark/{courseId}/{userId}")
    public ResponseEntity<?>bookMarkCourseController(@PathVariable("courseId")long courseId,@PathVariable("userId")long userId){
        return ResponseEntity.ok(studentServices.bookmarkCourseService(courseId,userId));
    }
    @PostMapping("un_mark/{courseId}/{userId}")
    public ResponseEntity<?>unMarkCourseController(@PathVariable("courseId")long courseId,@PathVariable("userId")long userId){
        return ResponseEntity.ok(studentServices.unMarkCourseService(courseId,userId));
   }
    @PostMapping("follow/{instructorId}/{studentId}")
    public ResponseEntity<?>followInstructorController(@PathVariable("instructorId")long instructorId,@PathVariable("studentId")long studentId){
        return ResponseEntity.ok(studentServices.followInstructorService(instructorId,studentId));
   }
    @PostMapping("un_follow/{instructorId}/{studentId}")
    public ResponseEntity<?>unFollowInstructor(@PathVariable("instructor")long instructorId,@PathVariable("studentId")long studentId){
        return ResponseEntity.ok(studentServices.unFollowInstructorService(instructorId,studentId));
   }
    @GetMapping("search/")
    public ResponseEntity<?>searchController(@RequestBody SearchDTO searchDTO ){
        return ResponseEntity.ok(studentServices.searchService(searchDTO));

   }
    @PostMapping("enroll/{studentId}/{courseId}")
    public ResponseEntity<?>enrollController(@PathVariable("studentId")long studentId,@PathVariable("courseId")long courseId ,@RequestBody PaymentDTO paymentDTO){
        return ResponseEntity.ok(studentServices.enrollCourseService(studentId,courseId,paymentDTO));

   }
    @GetMapping("show/details/{courseId}")
    public ResponseEntity<?>showDetailsCourseController(@PathVariable long courseId){
        return ResponseEntity.ok(studentServices.showDetailsCourseService(courseId));
   }
    @GetMapping("bookmarks/{userId}")
    private ResponseEntity<?>viewBookMarkedCoursesController(@PathVariable long userId){
        return ResponseEntity.ok(studentServices.viewBookMarkedCoursesService(userId));
    }
    @GetMapping("view/enrolled/{userId}")
    private ResponseEntity<?>viewEnrolledCourses(@PathVariable long userId){
        return ResponseEntity.ok(studentServices.viewEnrolledCoursesService(userId));
    }
    @GetMapping("take/quiz/{chapterId}")
    private ResponseEntity<?>takeQuizController(@PathVariable("chapterId")long chapterId){
        return ResponseEntity.ok(studentServices.takeQuiz(chapterId));
    }
    @GetMapping("get/{instructorId}/profile")
    private ResponseEntity<?>getInstructorProfile(@PathVariable("instructorId")long instructorId){
        return ResponseEntity.ok(studentServices.getInstructorProfileService(instructorId));
    }
//    @GetMapping("get/enrolments/{courseId}/{onDate}")
//    private ResponseEntity<?>getCourseEnrollments(@PathVariable("courseId")long courseId){
//        return ResponseEntity.ok(studentServices.getCourseEnrolments(courseId));
//    }
    //

}

