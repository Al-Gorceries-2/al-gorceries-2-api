package com.algorceries.api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity(name = "recipe_images")
public class RecipeImage {

    @Id
    @Column(name = "recipe_id")
    private String recipeId;

    @OneToOne(
        fetch = FetchType.LAZY,
        optional = false
    )
    @MapsId
    @JoinColumn(name = "recipe_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Recipe recipe;

    @Column(
        name = "data",
        nullable = false,
        length = 5 * 1024 * 1024
    )
    private byte[] data;

    @Column(
        name = "content_type",
        nullable = false
    )
    private String contentType;

    protected RecipeImage() {
        // noop
    }

    public RecipeImage(Recipe recipe) {
        this.recipe = recipe;
    }

    public void update(byte[] data, String contentType) {
        this.data = data;
        this.contentType = contentType;
    }

    public byte[] getData() {
        return data;
    }

    public String getContentType() {
        return contentType;
    }
}
