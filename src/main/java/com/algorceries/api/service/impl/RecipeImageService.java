package com.algorceries.api.service.impl;

import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.algorceries.api.entity.Recipe;
import com.algorceries.api.entity.RecipeImage;
import com.algorceries.api.repository.RecipeImageRepository;
import com.algorceries.api.service.IRecipeImageService;
import io.vavr.control.Option;

@Service
public class RecipeImageService implements IRecipeImageService {

    private final RecipeImageRepository recipeImageRepository;

    public RecipeImageService(RecipeImageRepository recipeImageRepository) {
        this.recipeImageRepository = recipeImageRepository;
    }

    @Override
    public Option<RecipeImage> findById(String id) {
        return recipeImageRepository.findByIdOption(id);
    }

    @Override
    @Transactional
    public RecipeImage save(Recipe recipe, byte[] data, String contentType) {
        final var image = recipeImageRepository.findById(recipe.getId()).orElseGet(() -> new RecipeImage(recipe));
        image.update(data, contentType);
        return recipeImageRepository.save(image);
    }
}
