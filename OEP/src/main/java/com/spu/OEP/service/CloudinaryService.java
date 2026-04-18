package com.spu.OEP.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.apache.tika.Tika;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;

@Service
@Qualifier("CloudinaryService")
public class CloudinaryService implements ICloudStorage {
    private final Cloudinary cloudinary;
    private final Tika tika = new Tika();
    private static final Set<String> ALLOWED_TYPES = Set.of(
            "image/jpeg", "image/png", "image/gif", "image/webp",
            "video/mp4", "video/webm", "video/quicktime",
            "application/pdf"
    );

    public CloudinaryService(Cloudinary cloudinary) {
        this.cloudinary = cloudinary;
    }

    private void validateFile(MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            throw new IOException("File is empty");
        }

        if (file.getSize() > 100 * 1024 * 1024) {
            throw new IOException("File size exceeds 100MB limit");
        }

        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || originalFilename.contains("..")) {
            throw new IOException("Invalid file name");
        }

        String mimeType = tika.detect(file.getBytes());
        if (!ALLOWED_TYPES.contains(mimeType)) {
            throw new IOException("Unsupported file type: " + mimeType);
        }
    }

    @Override
    public HashMap<String, String> uploadFile(MultipartFile file) throws IOException {
        validateFile(file);

        Map<String, Object> uploadOptions = new HashMap<>();
        uploadOptions.put("folder", "e-learning");
        uploadOptions.put("resource_type", "auto");

        // Sanitize filename and replace spaces
        String originalFilename = file.getOriginalFilename();
        String baseFilename = originalFilename != null ?
                originalFilename.substring(0, originalFilename.lastIndexOf('.'))
                        .replace(" ", "_") :  // Replace spaces with underscores
                "file";

        // Generate proper public ID WITHOUT folder prefix
        String publicId = UUID.randomUUID() + "_" + baseFilename;
        uploadOptions.put("public_id", publicId);

        try {
            Map<?, ?> uploadResult = cloudinary.uploader().upload(
                    file.getBytes(),
                    uploadOptions
            );

            // Verify response contains required fields
            if (!uploadResult.containsKey("public_id") || !uploadResult.containsKey("secure_url")) {
                throw new IOException("Invalid Cloudinary response: " + uploadResult);
            }

            HashMap<String, String> response = new HashMap<>();
            response.put("url", (String) uploadResult.get("secure_url"));
            response.put("publicId", (String) uploadResult.get("public_id"));

            return response;
        } catch (Exception e) {
            throw new IOException("Upload failed: " + e.getMessage());
        }
    }

    @Override
    public void deleteFile(String publicId, String resourceType) throws IOException {
        try {
            // Normalize public ID
            String normalizedPublicId = normalizePublicId(publicId);

            // Execute deletion
            Map<?, ?> result = cloudinary.uploader().destroy(
                    normalizedPublicId,
                    ObjectUtils.asMap(
                            "resource_type", resourceType,
                            "invalidate", true
                    )
            );

            if (!"ok".equals(result.get("result"))) {
                throw new IOException("Delete failed: " + result.get("result"));
            }
        } catch (Exception e) {
            throw new IOException("Delete operation failed: " + e.getMessage());
        }
    }

    // Simplified normalization
    private String normalizePublicId(String publicId) {
        if (publicId == null || publicId.isBlank()) return publicId;

        // Remove version prefix if exists (v123456/)
        if (publicId.startsWith("v")) {
            int firstSlash = publicId.indexOf('/');
            if (firstSlash > 0) {
                publicId = publicId.substring(firstSlash + 1);
            }
        }

        // Remove file extension
        if (publicId.contains(".")) {
            publicId = publicId.substring(0, publicId.lastIndexOf('.'));
        }

        return publicId;
    }
}