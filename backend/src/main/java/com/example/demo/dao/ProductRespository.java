package com.example.demo.dao;

import com.example.demo.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.CrossOrigin;

/**
 * Provides access to product data.
 * Supports browsing products by category and searching by name.
 */
@RepositoryRestResource
public interface ProductRespository extends JpaRepository<Product, Long> {
    /**
     * Finds products in a category.
     * @param id the category ID
     * @param pageable the pagination information
     * @return a page of products in the category
     */
    Page<Product> findByCategoryId(@Param("id") Long id, Pageable pageable);

    /**
     * Searches for products whose names contain the given text.
     * @param name the search text
     * @param pageable the pagination information
     * @return a page of matching products
     */
    Page<Product> findByNameContaining(@Param("name") String name, Pageable pageable);
}
