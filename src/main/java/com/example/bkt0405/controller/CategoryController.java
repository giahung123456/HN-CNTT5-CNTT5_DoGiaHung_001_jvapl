package com.example.bkt0405.controller;

import com.example.bkt0405.model.dto.CategoryDto;
import com.example.bkt0405.model.entity.Category;
import com.example.bkt0405.repository.CategoryRepository;
import com.example.bkt0405.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;
    private CategoryRepository artworkRepository;
    private CategoryDto categoryDto=new CategoryDto();
    public Page<Category> findAllAndPagination(Pageable page, String search) {
        return artworkRepository.findAllAndSearch(page, search);
    }

    @GetMapping
    public String listCategory(Model model){
        model.addAttribute("categories", categoryService.findAllAndPagination(Pageable.unpaged(), null));
        return "category";

    }

}
