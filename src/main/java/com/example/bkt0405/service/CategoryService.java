package com.example.bkt0405.service;

import com.example.bkt0405.model.dto.CategoryDto;
import com.example.bkt0405.model.entity.Category;
import com.example.bkt0405.repository.CategoryRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;
    public void dataSeed(){
        if(categoryRepository.count()==0){
            Category category1 = Category.builder()
                    .name("Painting")
                    .description("A painting is a visual artwork created using various mediums such as oil, acrylic, watercolor, or digital tools. It can depict a wide range of subjects, including landscapes, portraits, still life, and abstract compositions.")
                    .build();
            Category category2 = Category.builder()
                    .name("Sculpture")
                    .description("A sculpture is a three-dimensional artwork created by shaping or combining materials such as stone, metal, wood, or clay. Sculptures can be freestanding or reliefs and can represent a wide range of subjects, including human figures, animals, abstract forms, and more.")
                    .build();
            categoryRepository.save(category1);
            categoryRepository.save(category2);

        }


    }

        public CategoryDto findById(Long id){
            Category category=categoryRepository.findById(id).orElse(null);
            if(category==null){
                return null;
            }
            return CategoryDto
                    .builder()
                    .id(category.getId())
                    .title(category.getName())
                    .description(category.getDescription())
                    .build();

    }

    public @Nullable Object findAllAndPagination(Pageable unpaged, Object o) {
        return categoryRepository.findAllAndSearch(unpaged, (String) o);
    }
}
