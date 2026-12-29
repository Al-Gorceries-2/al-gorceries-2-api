package com.algorceries.api.service;

import com.algorceries.api.entity.Recipe;
import com.algorceries.api.entity.RecipeImage;
import io.vavr.control.Option;

public interface IRecipeImageService {

    Option<RecipeImage> findById(String id);

    RecipeImage save(Recipe recipe, byte[] data, String contentType);
}
