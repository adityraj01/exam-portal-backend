package org.learn.examportal.service;

import java.util.HashSet;
import java.util.Set;

import org.learn.examportal.exception.ResourceNotFoundException;
import org.learn.examportal.model.Quiz;
import org.learn.examportal.repository.QuizRepository;
import org.springframework.stereotype.Service;


@Service
public class QuizServiceImpl implements QuizService{

	private final QuizRepository quizRepository;

	public QuizServiceImpl(QuizRepository quizRepository) {
		this.quizRepository = quizRepository;
	}

	@Override
	public Quiz addQuiz(Quiz quiz) {
		return this.quizRepository.save(quiz);
	}

	@Override
	public Quiz updateQuiz(Quiz quiz) {
		return this.quizRepository.save(quiz);
	}

	@Override
	public Set<Quiz> getQuizzes() {
		return new HashSet<>(this.quizRepository.findAll());
	}

	@Override
	public Quiz getQuiz(Long quizId) {
		return this.quizRepository.findById(quizId)
				.orElseThrow(() -> new ResourceNotFoundException("Quiz not found with id: " + quizId));
	}

	@Override
	public void deleteQuiz(Long quizId) {
		this.quizRepository.deleteById(quizId);
	}

}
