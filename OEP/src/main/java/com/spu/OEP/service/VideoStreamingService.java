package com.spu.OEP.service;

import com.spu.OEP.model.ChapterSession;
import com.spu.OEP.repository.ChapterSessionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;


@Service
public class VideoStreamingService {
    @Autowired
    ChapterSessionRepo chapterSessionRepo;
    public HashMap<String,String>streamVideoService(long chapterId){
        HashMap<String,String>response=new HashMap<>();
        ChapterSession chapterSession= chapterSessionRepo.findById(chapterId).orElse(null);
        if (chapterSession==null){
            response.put("message","invalid chapter id");
            return response;
        }
        response.put("url",chapterSession.getURL());
        response.put("message","success");
        return response;
    }

}