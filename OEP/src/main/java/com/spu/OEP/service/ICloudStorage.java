package com.spu.OEP.service;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public interface ICloudStorage {
    HashMap<String,String> uploadFile(MultipartFile file) throws IOException;
    void deleteFile(String publicId,String resourceType) throws Exception;

    // cloud name: dtw0ypmk1
    // api key: 381244394867826
    // secrit key: iB6HtR6-M8sQWm-NIm14Z8jTTas
}
