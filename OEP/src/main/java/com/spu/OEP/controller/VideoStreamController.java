package com.spu.OEP.controller;

import com.spu.OEP.service.VideoStreamingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;

@RestController
@RequestMapping("session")
public class VideoStreamController {

    @Autowired
    private VideoStreamingService videoStreamingService;

    @GetMapping(value = "/{chapterId}/stream")
    public ResponseEntity<HashMap<String,String>> streamSession(@PathVariable("chapterId") long chapterId) {
        return ResponseEntity.ok(videoStreamingService.streamVideoService(chapterId));
    }
}