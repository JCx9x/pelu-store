package com.pelustore.category.infrastructure.config;

import com.pelustore.category.application.port.out.CategoryRepositoryPort;
import com.pelustore.category.application.usecase.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CategoryBeanConfig {

    @Bean
    public GetCategoryService getCategoryService(CategoryRepositoryPort port) {
        return new GetCategoryService(port);
    }

    @Bean
    public ListCategoriesService listCategoriesService(CategoryRepositoryPort port) {
        return new ListCategoriesService(port);
    }

    @Bean
    public CreateCategoryService createCategoryService(CategoryRepositoryPort port) {
        return new CreateCategoryService(port);
    }

    @Bean
    public DeleteCategoryService deleteCategoryService(CategoryRepositoryPort port) {
        return new DeleteCategoryService(port);
    }
}
