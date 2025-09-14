package com.javanbaker.blogprogram.service;

import com.javanbaker.blogprogram.dto.ImageModel;
import org.springframework.http.ResponseEntity;

import java.util.Map;

public interface ImageService {
    public ResponseEntity<Map> uploadImage(ImageModel imageModel);
}
