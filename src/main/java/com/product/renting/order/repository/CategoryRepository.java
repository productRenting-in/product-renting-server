package com.product.renting.order.repository;

import com.product.renting.order.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CategoryRepository extends JpaRepository<Category, UUID> {

    boolean existsByCategorySlugIgnoreCase(String categorySlug);

}
