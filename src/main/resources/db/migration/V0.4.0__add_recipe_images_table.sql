CREATE TABLE recipe_images (
    recipe_id    VARCHAR(36)  NOT NULL,
    data         BYTEA        NOT NULL,
    content_type VARCHAR(255) NOT NULL,
    PRIMARY KEY (recipe_id),
    CONSTRAINT fk_recipe_images_recipe FOREIGN KEY (recipe_id) REFERENCES recipes (id) ON DELETE CASCADE
);
