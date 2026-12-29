package org.learn.examportal.service;

import java.util.HashSet;
import java.util.Set;

import org.learn.examportal.exception.ResourceNotFoundException;
import org.learn.examportal.model.Question;
import org.learn.examportal.model.Quiz;
import org.learn.examportal.repository.QuestionRepository;
import org.springframework.stereotype.Service;


@Service
public class QuestionServiceImpl implements QuestionService{

	private final QuestionRepository questionRepository;

	public QuestionServiceImpl(QuestionRepository questionRepository) {
		this.questionRepository = questionRepository;
	}

	@Override
	public Question addQuestion(Question question) {
		return this.questionRepository.save(question);
	}

	@Override
	public Question updateQuestion(Question question) {
		return this.questionRepository.save(question);
	}

	@Override
	public Set<Question> getQuestions() {
		return new HashSet<>(this.questionRepository.findAll());
	}

	@Override
	public Question getQuestion(Long questionId) {
		return this.questionRepository.findById(questionId)
				.orElseThrow(() -> new ResourceNotFoundException("Question not found with id: " + questionId));
	}

	@Override
	public Set<Question> getQuestionsOfQuiz(Quiz quiz) {
		return this.questionRepository.findByQuiz(quiz);
	}

	@Override
	public void deleteQuestion(Long quesId) {
		Question question = new Question();
		question.setQuesId(quesId);
		this.questionRepository.delete(question);
	}

	

}
