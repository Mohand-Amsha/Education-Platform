package com.spu.OEP.controller;

import com.spu.OEP.DTO.*;
import com.spu.OEP.service.CommentManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Collection;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("comment/management")
public class CommentManagementController {
    @Autowired
    CommentManagementService commentManagementService;
    @PostMapping("postComment")
    public ResponseEntity<String>postCommentController(@RequestBody PostCommentDTO postCommentDTO){
        return ResponseEntity.ok(commentManagementService.postCommentService(postCommentDTO));
    }
    @GetMapping("view/comments/{courseId}")
    public ResponseEntity<?>viewCourseCommentsController(@PathVariable("courseId")long courseId){
        return ResponseEntity.ok(commentManagementService.viewCourseCommentsService(courseId));
    }

    // TODO: ٠٦/٠٨/٢٠٢٥ Automatically refresh for comments
    @PostMapping("edit/comment")
    public ResponseEntity<PostedCommentDTO>editCommentController(@RequestBody EditCommentDTO editCommentDTO) throws IOException {
        return ResponseEntity.ok(commentManagementService.editCommentService(editCommentDTO));
    }
    @DeleteMapping("delete/comment/{commentId}")
    public ResponseEntity<String>deleteCommentController(@PathVariable("commentId") long commentId){
        return ResponseEntity.ok(commentManagementService.deleteCommentService(commentId));
    }
    @PostMapping("set/most/frequent/{commentId}")
    public ResponseEntity<String>setAsMostFrequentComment(@PathVariable("commentId")long commentId){
        return ResponseEntity.ok(commentManagementService.setAsMostFrequentCommentService(commentId));

    }
    @GetMapping("view/most/frequent/comments")
    public ResponseEntity<?>viewMostFrequentCommentsController(@RequestParam("courseId")long courseId){
        return ResponseEntity.ok(commentManagementService.viewMostFrequentCommentsService(courseId));
    }
    @PostMapping("response/to/comment")
    public ResponseEntity<String>responseToCommentController(@RequestBody ResponseToCommentDTO responseToCommentDTO){
        return ResponseEntity.ok(commentManagementService.responseToCommentService(responseToCommentDTO));

    }
    @GetMapping("view/comment/response/{commentId}")
    public ResponseEntity<Collection<CommentResponseDTO>>viewCommentResponseController(@PathVariable("commentId")long commentId){
        return ResponseEntity.ok(commentManagementService.viewCommentResponsesService(commentId));
    }

}
