//package com.realestate.controller;
//
//
//import com.realestate.entity.Image;
//import com.realestate.service.ImageService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.io.IOException;
//
//@RestController
//@RequestMapping("/api/images")
//public class ImageController {
//
//    @Autowired
//    private ImageService imageService;
//
//
//    public Image uploadImage(@RequestParam("file") MultipartFile file) throws IOException{
//        Image images = imageService.uploadImage(file);
//        return images;
//    }
//}
