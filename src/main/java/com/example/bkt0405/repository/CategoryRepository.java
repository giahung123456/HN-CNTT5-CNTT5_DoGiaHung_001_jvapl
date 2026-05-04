package com.example.bkt0405.repository;


import com.example.bkt0405.model.entity.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    @Query("from Category c where (:search is null or c.name like concat('%',:search,'%') or c.description like concat('%',:search,'%') )")
     Page<Category> findAllAndSearch(Pageable pageable, @Param("search") String search);
}
