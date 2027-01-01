package org.learn.examportal.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.learn.examportal.exception.ResourceNotFoundException;
import org.learn.examportal.model.Category;
import org.learn.examportal.repository.CategoryRepository;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CategoryServiceImplTest {

	@Mock
	private CategoryRepository categoryRepository;

	@InjectMocks
	private CategoryServiceImpl categoryService;

	@Test
	void addCategorySavesAndReturnsCategory() {
		Category category = new Category();
		when(categoryRepository.save(category)).thenReturn(category);

		assertSame(category, categoryService.addCategory(category));
		verify(categoryRepository).save(category);
	}

	@Test
	void updateCategorySavesAndReturnsCategory() {
		Category category = new Category();
		when(categoryRepository.save(category)).thenReturn(category);

		assertSame(category, categoryService.updateCategory(category));
		verify(categoryRepository).save(category);
	}

	@Test
	void getCategoriesReturnsRepositoryResultsAsASet() {
		Category category = new Category();
		when(categoryRepository.findAll()).thenReturn(List.of(category));

		assertEquals(java.util.Set.of(category), categoryService.getCategories());
	}

	@Test
	void getCategoryReturnsMatchingCategory() {
		Category category = new Category();
		when(categoryRepository.findById(7L)).thenReturn(Optional.of(category));

		assertSame(category, categoryService.getCategory(7L));
	}

	@Test
	void getCategoryThrowsWhenCategoryDoesNotExist() {
		when(categoryRepository.findById(7L)).thenReturn(Optional.empty());

		ResourceNotFoundException exception = assertThrows(
				ResourceNotFoundException.class, () -> categoryService.getCategory(7L));

		assertEquals("Category not found with id: 7", exception.getMessage());
	}

	@Test
	void deleteCategoryDeletesCategoryWithRequestedId() {
		categoryService.deleteCategory(7L);

		org.mockito.ArgumentCaptor<Category> captor = org.mockito.ArgumentCaptor.forClass(Category.class);
		verify(categoryRepository).delete(captor.capture());
		assertEquals(7L, captor.getValue().getCid());
	}
}
