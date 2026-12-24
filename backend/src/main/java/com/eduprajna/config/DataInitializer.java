package com.eduprajna.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.eduprajna.entity.Category;
import com.eduprajna.repository.CategoryRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;

    public DataInitializer(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (categoryRepository.count() == 0) {
            Category c1 = new Category();
            c1.setName("Grocery");
            Category c2 = new Category();
            c2.setName("Personal Care");
            Category c3 = new Category();
            c3.setName("Home Essentials");
            categoryRepository.save(c1);
            categoryRepository.save(c2);
            categoryRepository.save(c3);
        }
    }
}
