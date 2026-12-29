package org.learn.examportal.service;

import org.learn.examportal.model.Question;
import org.learn.examportal.model.Quiz;

import java.util.Set;

public interface QuestionService {
	public Question addQuestion(Question question);
	public Question updateQuestion(Question question);
	public Set<Question> getQuestions();
	public Question getQuestion(Long questionId);
	public Set<Question> getQuestionsOfQuiz(Quiz quiz);
	public void deleteQuestion(Long quesId);
}
