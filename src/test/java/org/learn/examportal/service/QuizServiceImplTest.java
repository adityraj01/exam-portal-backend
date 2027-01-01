package org.learn.examportal.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.learn.examportal.exception.ResourceNotFoundException;
import org.learn.examportal.model.Quiz;
import org.learn.examportal.repository.QuizRepository;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class QuizServiceImplTest {

	@Mock
	private QuizRepository quizRepository;

	@InjectMocks
	private QuizServiceImpl quizService;

	@Test
	void addQuizSavesAndReturnsQuiz() {
		Quiz quiz = new Quiz();
		when(quizRepository.save(quiz)).thenReturn(quiz);

		assertSame(quiz, quizService.addQuiz(quiz));
		verify(quizRepository).save(quiz);
	}

	@Test
	void updateQuizSavesAndReturnsQuiz() {
		Quiz quiz = new Quiz();
		when(quizRepository.save(quiz)).thenReturn(quiz);

		assertSame(quiz, quizService.updateQuiz(quiz));
		verify(quizRepository).save(quiz);
	}

	@Test
	void getQuizzesReturnsRepositoryResultsAsASet() {
		Quiz quiz = new Quiz();
		when(quizRepository.findAll()).thenReturn(List.of(quiz));

		assertEquals(Set.of(quiz), quizService.getQuizzes());
	}

	@Test
	void getQuizReturnsMatchingQuiz() {
		Quiz quiz = new Quiz();
		when(quizRepository.findById(4L)).thenReturn(Optional.of(quiz));

		assertSame(quiz, quizService.getQuiz(4L));
	}

	@Test
	void getQuizThrowsWhenQuizDoesNotExist() {
		when(quizRepository.findById(4L)).thenReturn(Optional.empty());

		ResourceNotFoundException exception = assertThrows(
				ResourceNotFoundException.class, () -> quizService.getQuiz(4L));

		assertEquals("Quiz not found with id: 4", exception.getMessage());
	}

	@Test
	void deleteQuizDeletesById() {
		quizService.deleteQuiz(4L);

		verify(quizRepository).deleteById(4L);
	}
}
