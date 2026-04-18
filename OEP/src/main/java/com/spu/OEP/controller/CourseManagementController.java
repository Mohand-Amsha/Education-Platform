package com.spu.OEP.controller;
import com.spu.OEP.DTO.*;
import com.spu.OEP.service.CourseManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("course/management")
public class CourseManagementController {
    @Autowired
    CourseManagementService courseManagementService;
    @PostMapping("create/course")
    public ResponseEntity<PostCourseDTO> createCourseController(@RequestBody PostCourseDTO postCourseDTO) throws Exception {
        return ResponseEntity.ok(courseManagementService.createCourseService(postCourseDTO));
    }
    @PostMapping("upload/course/cover/{courseId}")
    public ResponseEntity<String>uploadCourseCoverController(@PathVariable("courseId") long courseId,@RequestPart("cover") MultipartFile cover) throws Exception {
        return ResponseEntity.ok(courseManagementService.uploadCourseCoverService(courseId,cover));
    }
    @DeleteMapping("delete/cover/{courseId}")
    public ResponseEntity<String>deleteCourseCover(@PathVariable("courseId")long courseId) throws IOException {
        return ResponseEntity.ok(courseManagementService.deleteCourseCoverService(courseId));
    }
    @PostMapping("create/chapter")
    public ResponseEntity<?>createChapterController(@RequestBody CreateChapterDTO createChapterDTO) throws Exception {
        return ResponseEntity.ok(courseManagementService.createChapterService(createChapterDTO));
    }
    @PostMapping("/cover/{chapterId}/chapter")
    public ResponseEntity<String>uploadChapterCoverController(@PathVariable("chapterId") long chapterId
            ,@RequestPart("cover") MultipartFile cover) throws Exception {
        return ResponseEntity.ok(courseManagementService.uploadChapterCoverService(chapterId,cover));
    }
    @DeleteMapping("/{chapterId}/delete/cover")
    public ResponseEntity<?>deleteChapterCoverController(@PathVariable("chapterId")long chapterId) throws IOException {
        return ResponseEntity.ok(courseManagementService.deleteChapterCoverService(chapterId));
    }
    @DeleteMapping("delete/chapter/{chapterId}")
    public ResponseEntity<?>deleteChapterController(@PathVariable("chapterId")long chapterId) throws Exception {
        return ResponseEntity.ok(courseManagementService.deleteChapterService(chapterId));
    }
    @PostMapping("/edit/chapter")
    public ResponseEntity<?>editChapterController(@RequestBody EditChapterDTO editChapterDTO) throws Exception {
        return ResponseEntity.ok(courseManagementService.editChapterService(editChapterDTO));
    }
    @GetMapping("list/chapters/{courseId}")
    public ResponseEntity<?>listChaptersController(@PathVariable("courseId")long courseId){
        return ResponseEntity.ok(courseManagementService.listChaptersService(courseId));
    }
    @GetMapping("get/chapter/{chapterId}")
    public ResponseEntity<GetChapterResponseDTO>getChapterController(@PathVariable("chapterId")long chapterId){
        return ResponseEntity.ok(courseManagementService.getChapterService(chapterId));
    }
    @PostMapping(path = "upload/session/{chapterId}" )
    public ResponseEntity<UploadSessionResponseDTO>uploadSessionController(@PathVariable("chapterId")long chapterId,@RequestPart("session") MultipartFile session) throws IOException {
        return ResponseEntity.ok(courseManagementService.uploadSessionService(chapterId,session));
    }
    @DeleteMapping("delete/session/{sessionId}")
    public ResponseEntity<?>deleteSessionController(@PathVariable("sessionId")long sessionId) throws Exception {
        return ResponseEntity.ok(courseManagementService.deleteSessionService(sessionId));
    }
    @DeleteMapping("delete/posted/course/{courseId}")
    public ResponseEntity<Collection<DeleteCourseResponseDTO>>deletePostedCourse(@PathVariable("courseId")long courseId) throws Exception {
        return ResponseEntity.ok(courseManagementService.deletePostedCourseService(courseId));
    }
    @PostMapping("update/course")
    public ResponseEntity<UpdateCourseResponseDTO>UpdateCourse(@RequestBody() UpdateCourseDTO updateCourseDTO) throws Exception {
        return ResponseEntity.ok(courseManagementService.updateCourseService(updateCourseDTO));
    }
    @PostMapping("rate/course")
    public ResponseEntity<String> rateCourse(@RequestBody RateCourseDTO rateCourseDTO){
        return ResponseEntity.ok(courseManagementService.rateCourseService(rateCourseDTO));
    }
    @GetMapping("display/course/rate")
    public ResponseEntity<DisplayRateDTO>displayCourseRate(@RequestParam("courseId")long courseId){
        return ResponseEntity.ok(courseManagementService.displayCourseRateService(courseId));
    }
    @GetMapping("show/course/categories")
    public ResponseEntity<List<Map<String,String>>> showCourseCategories(){
        return ResponseEntity.ok(courseManagementService.showCourseCategories());
    }
    @GetMapping("show/course/{courseId}")
    public ResponseEntity<ShowCourseDTO> showCourse(@PathVariable("courseId")long courseId){
        return ResponseEntity.ok(courseManagementService.showCourseService(courseId));
    }
    @GetMapping("show/posted/courses/{instructorId}")
    public ResponseEntity<List<ShowPostedCourseDTO>>showPostedCourses(@PathVariable("instructorId")long instructorId){
        return ResponseEntity.ok(courseManagementService.showPostedCourse(instructorId));
    }
}
