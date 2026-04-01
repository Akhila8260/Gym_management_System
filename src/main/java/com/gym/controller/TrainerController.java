//package com.gym.controller;
//
//import com.gym.service.FileService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//
//@RestController
//@RequestMapping("/api/trainers")
//@RequiredArgsConstructor
//public class TrainerController {
//
//    private final FileService fileService;
//
//    // Upload Trainer Image
//    @PostMapping("/upload")
//    public String uploadTrainerImage(@RequestParam("file") MultipartFile file) {
//        return fileService.uploadFile(file);
//    }
//}