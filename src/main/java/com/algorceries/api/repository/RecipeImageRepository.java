package com.algorceries.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.algorceries.api.entity.RecipeImage;
import io.vavr.control.Option;

public interface RecipeImageRepository extends JpaRepository<RecipeImage, String> {

    default Option<RecipeImage> findByIdOption(String id) {
        return Option.ofOptional(findById(id));
    }
}
