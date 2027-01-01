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
import org.learn.examportal.model.Question;
import org.learn.examportal.model.Quiz;
import org.learn.examportal.repository.QuestionRepository;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class QuestionServiceImplTest {

	@Mock
	private QuestionRepository questionRepository;

	@InjectMocks
	private QuestionServiceImpl questionService;

	@Test
	void addQuestionSavesAndReturnsQuestion() {
		Question question = new Question();
		when(questionRepository.save(question)).thenReturn(question);

		assertSame(question, questionService.addQuestion(question));
		verify(questionRepository).save(question);
	}

	@Test
	void updateQuestionSavesAndReturnsQuestion() {
		Question question = new Question();
		when(questionRepository.save(question)).thenReturn(question);

		assertSame(question, questionService.updateQuestion(question));
		verify(questionRepository).save(question);
	}

	@Test
	void getQuestionsReturnsRepositoryResultsAsASet() {
		Question question = new Question();
		when(questionRepository.findAll()).thenReturn(List.of(question));

		assertEquals(Set.of(question), questionService.getQuestions());
	}

	@Test
	void getQuestionReturnsMatchingQuestion() {
		Question question = new Question();
		when(questionRepository.findById(9L)).thenReturn(Optional.of(question));

		assertSame(question, questionService.getQuestion(9L));
	}

	@Test
	void getQuestionThrowsWhenQuestionDoesNotExist() {
		when(questionRepository.findById(9L)).thenReturn(Optional.empty());

		ResourceNotFoundException exception = assertThrows(
				ResourceNotFoundException.class, () -> questionService.getQuestion(9L));

		assertEquals("Question not found with id: 9", exception.getMessage());
	}

	@Test
	void getQuestionsOfQuizReturnsMatchingQuestions() {
		Quiz quiz = new Quiz();
		Set<Question> questions = Set.of(new Question());
		when(questionRepository.findByQuiz(quiz)).thenReturn(questions);

		assertSame(questions, questionService.getQuestionsOfQuiz(quiz));
	}

	@Test
	void deleteQuestionDeletesQuestionWithRequestedId() {
		questionService.deleteQuestion(9L);

		ArgumentCaptor<Question> captor = ArgumentCaptor.forClass(Question.class);
		verify(questionRepository).delete(captor.capture());
		assertEquals(9L, captor.getValue().getQuesId());
	}
}
