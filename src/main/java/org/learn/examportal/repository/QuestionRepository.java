package org.learn.examportal.repository;

import java.util.Set;

import org.learn.examportal.model.Question;
import org.learn.examportal.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuestionRepository extends JpaRepository<Question,Long>{

	Set<Question> findByQuiz(Quiz quiz);

}
