package com.bilibili.backend.controller;

import com.bilibili.backend.pojo.CustomResponse;
import com.bilibili.backend.service.category.MainCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MainCategoryController {
    @Autowired
    private MainCategoryService mainCategoryService;

    @GetMapping("/mc/getall")
    public CustomResponse getAll() {
        return mainCategoryService.getAll();
    }
}
