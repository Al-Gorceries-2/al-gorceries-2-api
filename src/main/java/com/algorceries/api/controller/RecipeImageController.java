package com.algorceries.api.controller;

import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.algorceries.api.security.JwtUserDetails;
import com.algorceries.api.service.IRecipeImageService;
import com.algorceries.api.service.impl.RecipeService;
import io.vavr.control.Try;

@RestController
@RequestMapping(path = "/recipeImages")
public class RecipeImageController {

    private final IRecipeImageService recipeImageService;
    private final RecipeService recipeService;

    public RecipeImageController(IRecipeImageService recipeImageService, RecipeService recipeService) {
        this.recipeImageService = recipeImageService;
        this.recipeService = recipeService;
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<byte[]> getRecipeImageById(
        @PathVariable("id") String id, @AuthenticationPrincipal JwtUserDetails user
    ) {
        return recipeImageService.findById(id)
            .toEither(HttpStatus.NOT_FOUND)
            .flatMap(
                image -> recipeService.findById(id)
                    .toEither(HttpStatus.NOT_FOUND)
                    .filterOrElse(
                        recipe -> recipe.getHousehold().getId().equals(user.getHouseholdId()),
                        recipe -> HttpStatus.FORBIDDEN
                    )
                    .map(recipe -> image)
            )
            .fold(
                status -> ResponseEntity.status(status).<byte[]>build(),
                image -> ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(image.getContentType()))
                    .body(image.getData())
            );
    }

    @PutMapping(
        path = "/{id}",
        consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<Void> putRecipeImage(
        @PathVariable("id") String id, @RequestPart("file") MultipartFile file,
        @AuthenticationPrincipal JwtUserDetails user
    ) {
        final var allowedTypes = Set.of("image/jpeg", "image/png", "image/webp");

        return recipeService.findById(id)
            .toEither(HttpStatus.NOT_FOUND)
            .filterOrElse(
                recipe -> recipe.getHousehold().getId().equals(user.getHouseholdId()),
                recipe -> HttpStatus.FORBIDDEN
            )
            .filterOrElse(recipe -> !file.isEmpty(), recipe -> HttpStatus.BAD_REQUEST)
            .filterOrElse(
                recipe -> file.getContentType() != null && allowedTypes.contains(file.getContentType()),
                recipe -> HttpStatus.UNSUPPORTED_MEDIA_TYPE
            )
            .flatMap(
                recipe -> Try.of(file::getBytes)
                    .toEither()
                    .mapLeft(error -> HttpStatus.INTERNAL_SERVER_ERROR)
                    .peek(data -> recipeImageService.save(recipe, data, file.getContentType()))
            )
            .fold(status -> ResponseEntity.status(status).<Void>build(), data -> ResponseEntity.noContent().build());
    }
}
