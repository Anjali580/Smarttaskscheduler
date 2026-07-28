package com.scheduler.mapper;
import com.scheduler.models.Category;
import com.scheduler.dto.CategoryDTO;
public class CategoryMapper implements Mapper<Category, CategoryDTO> {
    @Override public CategoryDTO toDTO(Category entity) {
        CategoryDTO dto = new CategoryDTO(); dto.setId(entity.getId()); dto.setName(entity.getName()); return dto;
    }
    @Override public Category toEntity(CategoryDTO dto) {
        return new Category(dto.getId(), dto.getName());
    }
}